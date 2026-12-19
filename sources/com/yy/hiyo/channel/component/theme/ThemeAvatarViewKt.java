package com.yy.hiyo.channel.component.theme;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.BackgroundExpand;
import net.ihago.channel.srv.mgr.BackgroundExpandType;
import net.ihago.channel.srv.mgr.BackgroundOverlayAttr;
import net.ihago.channel.srv.mgr.BackgroundOverlayAttrInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThemeAvatarViewKt {
    public static final /* synthetic */ String a(Background r0) {
        return d(r0);
    }

    public static final /* synthetic */ String b(BackgroundOverlayAttr r0) {
        return f(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final IThemeAvatarView c(@NotNull Context r3, @NotNull Background r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "background");
        m.l("ThemeAvatarView", "createThemeAvatarView " + d(r4), new Object[0]);
        Integer r5 = r4.expand.type;
        int r0 = BackgroundExpandType.BET_OVERLAY_ATTR_INFO.getValue();
        int r1 = 2;
        AttributeSet r2 = null;
        Object[] r6 = 0;
        Object[] r7 = 0;
        Object[] r8 = 0;
        if (r5 == null) goto L9;
        if (r5.intValue() != r0) goto L9;
        return new ThemeAvatarView2(r3, r2, r1, r8 == true ? 1 : 0);
    L9:
        return new ThemeAvatarView(r3, r7 == true ? 1 : 0, r1, r6 == true ? 1 : 0);
    }

    private static final String d(Background r11) {
        StringBuilder r0 = new StringBuilder();
        r0.append("Background{expand:");
        BackgroundExpand r1 = r11.expand;
        Intrinsics.checkNotNullExpressionValue(r1, "expand");
        r0.append(e(r1));
        r0.append(", extra_attribute:");
        List<BackgroundOverlayAttr> r2 = r11.overlay_attrs;
        Intrinsics.checkNotNullExpressionValue(r2, "overlay_attrs");
        r0.append(r.r0(r2, null, null, null, 0, null, ThemeAvatarViewKt$hgString$1.INSTANCE, 31, null));
        r0.append('}');
        return r0.toString();
    }

    private static final String e(BackgroundExpand r2) {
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
        r0.append(g(r3));
        r0.append('}');
        return r0.toString();
    }

    private static final String f(BackgroundOverlayAttr r2) {
        return "BackgroundOverlayAttr{type:" + r2.type + ", frame_url:" + r2.frame_url + ", offset_x:" + r2.offset_x + ", offset_y:" + r2.offset_y + ", display_size:" + r2.display_size + ", color:" + r2.color + '}';
    }

    private static final String g(BackgroundOverlayAttrInfo r2) {
        return "BackgroundOverlayAttrInfo{uid:" + r2.uid + ", source:" + r2.source + ", text:" + r2.text + '}';
    }

    public static final boolean h(@Nullable Background r3) {
        if (r3 == null) goto L4;
        BackgroundExpand r4 = r3.expand;
    L6:
        if (r4 != null) goto L8;
        return false;
    L8:
        Integer r1 = r4.type;
        int r2 = BackgroundExpandType.BET_USER_INFO.getValue();
        if (r1 != null) goto L12;
    L13:
        Integer r5 = r4.type;
        int r6 = BackgroundExpandType.BET_OVERLAY_ATTR_INFO.getValue();
        if (r5 != null) goto L17;
        return false;
    L17:
        if (r5.intValue() != r6) goto L20;
    L18:
        return true;
    L20:
        return false;
    L12:
        if (r1.intValue() == r2) goto L18;
    L4:
        r4 = null;
        goto L6
    }

    public static final void i(@NotNull VoiceRoomThemeHandler r3, @NotNull FrameLayout r4, @Nullable Background r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "container");
        StringBuilder r6 = new StringBuilder();
        r6.append("setThemeAvatar ");
        if (r5 == null) goto L5;
        String r0 = d(r5);
    L6:
        r6.append(r0);
        m.l("ThemeAvatarView", r6.toString(), new Object[0]);
        View r1 = r4.findViewById(R.id.theme_avatar);
        if (r1 == null) goto L20;
        if (r1.getParent() == null) goto L20;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L20;
        throw e;
    L20:
        if (h(r5) == true) goto L23;
        if (r1 == null) goto L27;
        k.E(r1);
        return;
    L27:
        return;
    L23:
        Context r7 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "container.context");
        Intrinsics.e(r5);
        IThemeAvatarView r8 = c(r7, r5);
        r8.setId(R.id.theme_avatar);
        int r9 = w0.i();
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(r9, (int) ((r9 * 1680) / 720.0f));
        r10.gravity = 81;
        r4.addView(r8, r10);
        r8.a(f.c.a, r5, 15.0f);
        return;
    L5:
        r0 = null;
        goto L6
    }
}
