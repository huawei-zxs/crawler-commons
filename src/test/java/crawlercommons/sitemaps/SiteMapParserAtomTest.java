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
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class SiteMapParserAtomTest {

    @Test
    public void testAtomLinkWithoutHref() throws UnknownFormatException, IOException {
        SiteMapParser parser = new SiteMapParser();
        String contentType = "text/xml";
        StringBuilder scontent = new StringBuilder(1024);
        scontent.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>") //
                        .append("<feed xmlns=\"http://www.w3.org/2005/Atom\">") //
                        .append("<title>Example Feed</title>") //
                        .append("<link href=\"http://example.org/feed/\" rel=\"self\" />") //
                        .append("<entry>") //
                        .append("<title>Atom-Powered Robots Run Amok</title>") //
                        .append("<link rel=\"alternate\" type=\"text/html\" />") //
                        .append("<link href=\"http://example.org/2003/12/13/atom03\" />") //
                        .append("<id>urn:uuid:1225c695-cfb8-4ebb-aaaa-80da344efa6a</id>") //
                        .append("<updated>2003-12-13T18:30:02Z</updated>") //
                        .append("</entry>") //
                        .append("</feed>");
        byte[] content = scontent.toString().getBytes(UTF_8);
        URL url = new URL("http://example.org/atom.xml");

        SiteMap sm = (SiteMap) parser.parseSiteMap(contentType, content, url);
        assertEquals(1, sm.getSiteMapUrls().size());
        assertEquals(new URL("http://example.org/2003/12/13/atom03"), sm.getSiteMapUrls().iterator().next().getUrl());
    }
}
