package eus.atakeu.plugin;

import android.content.Context;

import com.atak.plugins.impl.AbstractPluginLifecycle;

/** Punto de entrada que ATAK carga desde assets/plugin.xml. */
public class EuskaraLifecycle extends AbstractPluginLifecycle {

    public EuskaraLifecycle(Context ctx) {
        super(ctx, new EuskaraMapComponent());
    }
}
