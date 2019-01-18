/**
 * Copyright 2016 Crawler-Commons
 * 
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *     http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package crawlercommons.sitemaps;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.net.URL;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class SiteMapParserEncodingTest {

    /**
     * Sitemap URLs may contain non-ASCII characters (umlauts, CJK, etc.)
     * encoded as UTF-8. The parser must decode the XML bytes as UTF-8 and
     * preserve the exact URL strings.
     */
    @Test
    public void testSitemapXMLWithUtf8Urls() throws UnknownFormatException, IOException {
        SiteMapParser parser = new SiteMapParser();
        String contentType = "text/xml";
        String[] urls = new String[] { //
                        "http://www.example.com/\u00fcberblick.html", // "ueberblick.html"
                        "http://www.example.com/stra\u00dfe.html", // "strasse.html"
                        "http://www.example.com/\u65e5\u672c\u8a9e.html" // "nihongo.html"
        };
        StringBuilder scontent = new StringBuilder(1024);
        scontent.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                        .append("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">");
        for (String u : urls) {
            scontent.append("<url><loc>").append(u).append("</loc></url>");
        }
        scontent.append("</urlset>");
        byte[] content = scontent.toString().getBytes(UTF_8);
        URL url = new URL("http://www.example.com/sitemap.xml");

        AbstractSiteMap asm = parser.parseSiteMap(contentType, content, url);
        assertFalse(asm.isIndex());
        assertTrue(asm instanceof SiteMap);

        SiteMap sm = (SiteMap) asm;
        assertEquals(urls.length, sm.getSiteMapUrls().size());
        SiteMapURL[] found = sm.getSiteMapUrls().toArray(new SiteMapURL[urls.length]);
        for (int i = 0; i < found.length; i++) {
            assertEquals(urls[i], found[i].getUrl().toExternalForm());
        }
    }
}
