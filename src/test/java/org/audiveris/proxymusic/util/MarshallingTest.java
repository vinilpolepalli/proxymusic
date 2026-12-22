//------------------------------------------------------------------------------------------------//
//                                                                                                //
//                                  M a r s h a l l i n g T e s t                                 //
//                                                                                                //
//------------------------------------------------------------------------------------------------//
// <editor-fold defaultstate="collapsed" desc="hdr">
//  Copyright © Audiveris 2026. All rights reserved.
//  This software is released under the GNU Lesser General Public License v3.
//  Go to https://github.com/Audiveris/proxymusic/issues to report bugs or suggestions.
//------------------------------------------------------------------------------------------------//
// </editor-fold>
package org.audiveris.proxymusic.util;

import org.audiveris.proxymusic.ScorePartwise;
import org.audiveris.proxymusic.opus.Opus;

import junit.framework.TestCase;

import org.junit.Test;

import java.io.ByteArrayOutputStream;

/**
 * Class {@code MarshallingTest} checks the MusicXML version written in marshalled files.
 */
public class MarshallingTest
        extends TestCase
{
    //~ Methods ------------------------------------------------------------------------------------
    @Test
    public void testPartwiseVersion ()
            throws Exception
    {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        Marshalling.marshal(new ScorePartwise(), os, true, 2);

        String xml = os.toString("UTF-8");
        assertTrue(xml, xml.contains("\"-//Recordare//DTD MusicXML 4.0 Partwise//EN\""));
        assertTrue(xml, xml.contains("<score-partwise version=\"4.0\""));

        // The signature still refers to the ProxyMusic version
        assertTrue(
                xml,
                xml.contains("<software>ProxyMusic " + ProgramId.VERSION + "</software>"));
    }

    @Test
    public void testOpusVersion ()
            throws Exception
    {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        Marshalling.marshal(new Opus(), os);

        String xml = os.toString("UTF-8");
        assertTrue(xml, xml.contains("\"-//Recordare//DTD MusicXML 4.0 Opus//EN\""));
    }
}
