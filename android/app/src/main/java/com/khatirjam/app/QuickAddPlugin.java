package com.khatirjam.app;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "QuickAdd")
public class QuickAddPlugin extends Plugin {
    @PluginMethod
    public void enable(PluginCall call) {
        QuickAddStore.setEnabled(getContext(), true);
        QuickAddNotifier.show(getContext(), null);
        call.resolve();
    }

    @PluginMethod
    public void disable(PluginCall call) {
        QuickAddStore.setEnabled(getContext(), false);
        QuickAddNotifier.hide(getContext());
        call.resolve();
    }

    @PluginMethod
    public void isEnabled(PluginCall call) {
        JSObject r = new JSObject();
        r.put("enabled", QuickAddStore.isEnabled(getContext()));
        call.resolve(r);
    }

    /** خرج‌های نوشته‌شده در اعلان را برمی‌گرداند و صف را خالی می‌کند. */
    @PluginMethod
    public void drain(PluginCall call) {
        JSObject r = new JSObject();
        r.put("items", QuickAddStore.drain(getContext()));
        if (QuickAddStore.isEnabled(getContext())) QuickAddNotifier.show(getContext(), null);
        call.resolve(r);
    }
}
