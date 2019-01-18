/**
 * Copyright 2026 Crawler-Commons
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

import java.io.IOException;
import java.net.URL;

import org.junit.Test;

/**
 * Regression tests for parsing sitemaps with non-ASCII characters in URLs.
 */
public class SiteMapParserEncodingTest {

    @Test
    public void testUtf8UrlParsedCorrectly() throws IOException, UnknownFormatException {
        SiteMapParser parser = new SiteMapParser(false);
        String contentType = "text/xml";
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                + "<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">"
                + "<url><loc>http://www.example.com/\u00fcber</loc></url>"
                + "</urlset>";
        byte[] content = xml.getBytes(UTF_8);
        URL url = new URL("http://www.example.com/sitemap.xml");
        SiteMap sm = (SiteMap) parser.parseSiteMap(contentType, content, url);
        assertEquals(1, sm.getSiteMapUrls().size());
        assertEquals("http://www.example.com/\u00fcber", sm.getSiteMapUrls().iterator().next().getUrl().toString());
    }
}
