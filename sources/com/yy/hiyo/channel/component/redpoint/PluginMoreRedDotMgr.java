package com.yy.hiyo.channel.component.redpoint;

import com.yy.base.utils.i1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PluginMoreRedDotMgr {

    @NotNull
    public static final PluginMoreRedDotMgr a = null;

    @NotNull
    private static final i1 b = null;

    public static final enum RedType extends Enum<RedType> {
        private static final /* synthetic */ RedType[] $VALUES = null;
        public static final RedType ACT = null;
        public static final RedType PLUGIN = null;
        public static final RedType TOOLS = null;

        private static final /* synthetic */ RedType[] $values() {
            return new RedType[]{TOOLS, PLUGIN, ACT};
        }

        static {
            TOOLS = new RedType("TOOLS", 0);
            PLUGIN = new RedType("PLUGIN", 1);
            ACT = new RedType("ACT", 2);
            $VALUES = $values();
        }

        private RedType(String r1, int r2) {
            super(r1, r2);
        }

        public static RedType valueOf(String r1) {
            return (RedType) Enum.valueOf(RedType.class, r1);
        }

        public static RedType[] values() {
            return (RedType[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RedType.values().length];
            r0[RedType.TOOLS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[RedType.PLUGIN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        a = new PluginMoreRedDotMgr();
        b = i1.b.a("PluginMoreRedDot");
    }

    private PluginMoreRedDotMgr() {
    }

    public final boolean a(@NotNull RedType r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "redType");
        int r6 = a.a[r4.ordinal()];
        if (r6 == 1) goto L15;
        if (r6 == 2) goto L11;
        if (b.getBoolean("key_act_panel_red_dot", false) == true) goto L18;
        if (r5 == false) goto L18;
        return true;
    L18:
        return false;
    L11:
        if (b.getBoolean("key_plugin_panel_red_dot", false) == true) goto L18;
        if (r5 == false) goto L18;
        return true;
    L15:
        if (b.getBoolean("key_tools_panel_red_dot", false) == true) goto L18;
        if (r5 == false) goto L18;
        return true;
    }

    public final void b(@NotNull RedType r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "redType");
        int r4 = a.a[r2.ordinal()];
        if (r4 != 1) goto L5;
        i1 r5 = b;
        String r0 = "key_tools_panel_red_dot";
    L9:
        r5.putBoolean(r0, r3);
        return;
    L5:
        if (r4 == 2) goto L7;
        r5 = b;
        r0 = "key_act_panel_red_dot";
        goto L9
    L7:
        r5 = b;
        r0 = "key_plugin_panel_red_dot";
        goto L9
    }
}
