package com.applovin.impl.adview;

import android.webkit.WebSettings;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    private final JSONObject a;

    public m(JSONObject r1) {
        this.a = r1;
    }

    Integer a() {
        String r0 = JsonUtils.getString(this.a, "mixed_content_mode", null);
        if (StringUtils.isValidString(r0) == true) goto L5;
    L15:
        return null;
    L5:
        if ("always_allow".equalsIgnoreCase(r0) == false) goto L10;
        int r1 = 0;
    L8:
        return Integer.valueOf(r1);
    L10:
        if ("never_allow".equalsIgnoreCase(r0) == false) goto L13;
        r1 = 1;
        goto L8
    L13:
        if ("compatibility_mode".equalsIgnoreCase(r0) == false) goto L15;
        r1 = 2;
        goto L8
    }

    WebSettings.PluginState b() {
        String r0 = JsonUtils.getString(this.a, "plugin_state", null);
        if (StringUtils.isValidString(r0) == true) goto L5;
    L16:
        return null;
    L5:
        if ("on".equalsIgnoreCase(r0) == false) goto L9;
        return WebSettings.PluginState.ON;
    L9:
        if ("on_demand".equalsIgnoreCase(r0) == false) goto L13;
        return WebSettings.PluginState.ON_DEMAND;
    L13:
        if ("off".equalsIgnoreCase(r0) == false) goto L16;
        return WebSettings.PluginState.OFF;
    }

    Boolean c() {
        return JsonUtils.getBoolean(this.a, "geolocation_enabled", null);
    }

    Boolean d() {
        return JsonUtils.getBoolean(this.a, "allow_content_access", null);
    }

    Boolean e() {
        return JsonUtils.getBoolean(this.a, "allow_file_access", null);
    }

    Boolean f() {
        return JsonUtils.getBoolean(this.a, "allow_file_access_from_file_urls", null);
    }

    Boolean g() {
        return JsonUtils.getBoolean(this.a, "allow_universal_access_from_file_urls", null);
    }

    Boolean h() {
        return JsonUtils.getBoolean(this.a, "display_zoom_controls", null);
    }

    Boolean i() {
        return JsonUtils.getBoolean(this.a, "load_with_overview_mode", null);
    }

    Boolean j() {
        return JsonUtils.getBoolean(this.a, "need_initial_focus", null);
    }

    Boolean k() {
        return JsonUtils.getBoolean(this.a, "offscreen_pre_raster", null);
    }

    Boolean l() {
        return JsonUtils.getBoolean(this.a, "save_form_data", null);
    }

    Boolean m() {
        return JsonUtils.getBoolean(this.a, "algorithmic_darkening_allowed", null);
    }

    Boolean n() {
        return JsonUtils.getBoolean(this.a, "block_network_image", null);
    }

    Boolean o() {
        return JsonUtils.getBoolean(this.a, "loads_images_automatically", null);
    }

    Boolean p() {
        return JsonUtils.getBoolean(this.a, "use_built_in_zoom_controls", null);
    }

    Boolean q() {
        return JsonUtils.getBoolean(this.a, "use_wide_view_port", null);
    }
}
