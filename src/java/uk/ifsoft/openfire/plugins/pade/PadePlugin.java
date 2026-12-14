package uk.ifsoft.openfire.plugins.pade;

import java.io.File;
import org.jivesoftware.openfire.container.Plugin;
import org.jivesoftware.openfire.container.PluginManager;
import org.jivesoftware.util.JiveGlobals;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Pade 3.0 (jakarta) - minimal Openfire plugin that exposes the Galene
 * audio/video conferencing endpoint configuration to XMPP clients and serves
 * the bundled SIP softphone pages under /pade/.
 *
 * Properties (Openfire system properties):
 *   pade.galene.url   public base URL of the Galene SFU (default https://localhost:8443/galene)
 */
public class PadePlugin implements Plugin {
    private static final Logger Log = LoggerFactory.getLogger(PadePlugin.class);
    public static final String GALENE_URL = "pade.galene.url";

    @Override
    public void initializePlugin(PluginManager manager, File pluginDirectory) {
        Log.info("Pade 3.0 starting; Galene URL = {}", getGaleneUrl());
    }

    @Override
    public void destroyPlugin() {
        Log.info("Pade 3.0 stopped");
    }

    public static String getGaleneUrl() {
        return JiveGlobals.getProperty(GALENE_URL, "https://localhost:8443/galene");
    }
}
