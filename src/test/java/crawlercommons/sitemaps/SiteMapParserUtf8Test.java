package crawlercommons.sitemaps;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.net.URL;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import crawlercommons.sitemaps.AbstractSiteMap.SitemapType;

@RunWith(JUnit4.class)
public class SiteMapParserUtf8Test {

    @Test
    public void testUtf8SitemapWithNonAsciiUrl() throws UnknownFormatException, IOException {
        SiteMapParser parser = new SiteMapParser();
        String contentType = "text/xml";
        String scontent = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" //
                        + "<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n" //
                        + "  <url><loc>http://www.example.com/中文.html</loc></url>\n" //
                        + "</urlset>";
        byte[] content = scontent.getBytes(UTF_8);
        URL url = new URL("http://www.example.com/sitemap.xml");

        AbstractSiteMap asm = parser.parseSiteMap(contentType, content, url);
        assertEquals(false, asm.isIndex());
        assertEquals(SitemapType.XML, asm.getType());

        SiteMap sm = (SiteMap) asm;
        assertEquals(1, sm.getSiteMapUrls().size());
        SiteMapURL[] found = sm.getSiteMapUrls().toArray(new SiteMapURL[1]);
        assertEquals(new URL("http://www.example.com/中文.html").toExternalForm(), found[0].getUrl().toExternalForm());
    }

    @Test
    public void testUtf8TextSitemapWithNonAsciiUrl() throws UnknownFormatException, IOException {
        SiteMapParser parser = new SiteMapParser();
        String contentType = "text/plain";
        String scontent = "http://www.example.com/中文.html\nhttp://www.example.com/catalog?item=1";
        byte[] content = scontent.getBytes(UTF_8);
        URL url = new URL("http://www.example.com/sitemap.txt");

        AbstractSiteMap asm = parser.parseSiteMap(contentType, content, url);
        assertEquals(false, asm.isIndex());
        assertEquals(SitemapType.TEXT, asm.getType());

        SiteMap sm = (SiteMap) asm;
        assertEquals(2, sm.getSiteMapUrls().size());
        SiteMapURL[] found = sm.getSiteMapUrls().toArray(new SiteMapURL[2]);
        assertEquals(new URL("http://www.example.com/中文.html").toExternalForm(), found[0].getUrl().toExternalForm());
    }
}
