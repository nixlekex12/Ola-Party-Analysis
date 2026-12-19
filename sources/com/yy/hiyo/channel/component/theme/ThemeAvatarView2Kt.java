package com.yy.hiyo.channel.component.theme;

import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.BackgroundExpand;
import net.ihago.channel.srv.mgr.BackgroundOverlayAttr;
import net.ihago.channel.srv.mgr.BackgroundOverlayAttrInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class ThemeAvatarView2Kt {
    public static final /* synthetic */ String a(Background r0) {
        return c(r0);
    }

    public static final /* synthetic */ String b(BackgroundOverlayAttr r0) {
        return e(r0);
    }

    private static final String c(Background r11) {
        StringBuilder r0 = new StringBuilder();
        r0.append("Background{expand:");
        BackgroundExpand r1 = r11.expand;
        Intrinsics.checkNotNullExpressionValue(r1, "expand");
        r0.append(d(r1));
        r0.append(", extra_attribute:");
        List<BackgroundOverlayAttr> r2 = r11.overlay_attrs;
        Intrinsics.checkNotNullExpressionValue(r2, "overlay_attrs");
        r0.append(r.r0(r2, null, null, null, 0, null, ThemeAvatarView2Kt$hgString$1.INSTANCE, 31, null));
        r0.append('}');
        return r0.toString();
    }

    private static final String d(BackgroundExpand r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append("BackgroundExpand{type:");
        r0.append(r2.type);
        r0.append(", user_info:{uid:");
        r0.append(r2.user_info.uid);
        r0.append(", frame_avatar:");
        r0.append(r2.user_info.frame_avatar);
        r0.append(", frame_nick:");
        r0.append(r2.user_info.frame_nick);
        r0.append("}, overlay_attr_info:");
        BackgroundOverlayAttrInfo r3 = r2.overlay_attr_info;
        Intrinsics.checkNotNullExpressionValue(r3, "overlay_attr_info");
        r0.append(f(r3));
        r0.append('}');
        return r0.toString();
    }

    private static final String e(BackgroundOverlayAttr r2) {
        return "BackgroundOverlayAttr{type:" + r2.type + ", display_size:" + r2.display_size + ", frame_url:" + r2.frame_url + ", offset_x:" + r2.offset_x + ", offset_y:" + r2.offset_y + ", color:" + r2.color + '}';
    }

    private static final String f(BackgroundOverlayAttrInfo r2) {
        return "BackgroundOverlayAttrInfo{uid:" + r2.uid + ", source:" + r2.source + ", text:" + r2.text + '}';
    }
}
