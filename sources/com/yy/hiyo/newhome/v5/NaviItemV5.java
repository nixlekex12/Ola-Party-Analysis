package com.yy.hiyo.newhome.v5;

import android.content.res.ColorStateList;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.x0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.navigationbar.IconInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NaviItemV5 extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private b icons;

    @KvoFieldAnnotation(name = "selected")
    private boolean selected;

    @KvoFieldAnnotation(name = "svga")
    @NotNull
    private String svga;

    @KvoFieldAnnotation(name = "title")
    @NotNull
    private String title;

    @Nullable
    private ColorStateList titleColor;

    @NotNull
    private final HomeNaviType type;

    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.NaviItemV5$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2200a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[HomeNaviType.values().length];
                r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
            L15:
                r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
            L23:
                r0[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
            L17:
                r0[HomeNaviType.CHAT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
            L19:
                r0[HomeNaviType.ME.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
            L8:
                a = r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final NaviItemV5 a(@NotNull HomeNaviType r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "type");
            Intrinsics.checkNotNullParameter(r4, "svga");
            NaviItemV5 r0 = new NaviItemV5(r3, null);
            r0.setSvga(r4);
            int r5 = C2200a.a[r3.ordinal()];
            if (r5 != 1) goto L5;
            int r6 = R.string.short_tips_nav_channel;
        L22:
            String r7 = x0.k(r6);
            Intrinsics.checkNotNullExpressionValue(r7, "getString(\n             …          }\n            )");
            r0.setTitle(r7);
            return r0;
        L5:
            if (r5 != 2) goto L7;
            r6 = R.string.game_tab_title;
            goto L22
        L7:
            if (r5 == 3) goto L17;
            if (r5 != 4) goto L11;
            r6 = R.string.chats;
            goto L22
        L11:
            if (r5 != 5) goto L14;
            r6 = R.string.short_tips_nav_me;
            goto L22
        L14:
            throw new NoWhenBranchMatchedException();
        L17:
            if (Intrinsics.c(r4, "Match.svga") == false) goto L19;
            r6 = R.string.short_tips_nav_discover_new;
            goto L22
        L19:
            r6 = R.string.short_tips_nav_discover;
            goto L22
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final NaviItemV5 b(@NotNull HomeNaviType r11, @NotNull IconInfo r12) {
            Intrinsics.checkNotNullParameter(r11, "type");
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.FROM);
            String r1 = null;
            NaviItemV5 r0 = new NaviItemV5(r11, 0 == true ? 1 : 0);
            String r2 = r12.content;
            String r3 = "";
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            boolean r5 = true;
            if (r2.length() != 0) goto L8;
            boolean r4 = true;
        L9:
            if (r4 == false) goto L16;
            NaviItemV5 r6 = NaviData.e.a().get(r11);
            if (r6 == null) goto L13;
            r2 = r6.getTitle();
        L14:
            if (r2 != null) goto L16;
            r2 = "";
            goto L16
        L13:
            r2 = null;
        L16:
            r0.setTitle(r2);
            if (CommonExtensionsKt.k(r12.content_color) == true) goto L19;
        L21:
            String r7 = r12.svga_url;
            Intrinsics.checkNotNullExpressionValue(r7, "from.svga_url");
            if (r7.length() <= 0) goto L24;
            boolean r8 = true;
        L25:
            if (r8 == false) goto L30;
            String r13 = r12.svga_url;
            if (r13 != null) goto L29;
            r13 = "";
        L29:
            r0.setSvga(r13);
        L54:
            if (r0.getIcons().c() == false) goto L56;
        L67:
            return r0;
        L56:
            if (r0.getSvga().length() == 0) goto L59;
            r5 = false;
        L59:
            if (r5 == false) goto L67;
            NaviItemV5 r14 = NaviData.e.a().get(r11);
            if (r14 == null) goto L63;
            r1 = r14.getSvga();
        L63:
            if (r1 == null) goto L66;
            r3 = r1;
        L66:
            r0.setSvga(r3);
            goto L67
        L30:
            String r9 = r12.selected_icon_url;
            if (r9 != null) goto L33;
        L36:
            boolean r10 = true;
        L37:
            if (r10 == true) goto L54;
            String r15 = r12.unselected_icon_url;
            if (r15 != null) goto L41;
        L44:
            boolean r16 = true;
        L45:
            if (r16 == true) goto L54;
            String r17 = r12.unselected_icon_url;
            if (r17 != null) goto L49;
            r17 = "";
        L49:
            String r18 = r12.selected_icon_url;
            if (r18 != null) goto L52;
            r18 = "";
        L52:
            r0.setIcons(new b(r17, r18));
            goto L54
        L41:
            if (r15.length() == 0) goto L44;
            r16 = false;
            goto L45
        L33:
            if (r9.length() == 0) goto L36;
            r10 = false;
            goto L37
        L24:
            r8 = false;
            goto L25
        L19:
            if (CommonExtensionsKt.k(r12.unselected_content_color) == false) goto L21;
            r0.setTitleColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[]{-16842913}}, new int[]{com.yy.base.utils.i.f(r12.content_color, -16777216), com.yy.base.utils.i.f(r12.unselected_content_color, -16777216)}));
            goto L21
        L8:
            r4 = false;
            goto L9
        }
    }

    public static final class b {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        public b(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "normal");
            Intrinsics.checkNotNullParameter(r3, "selected");
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ b(String r2, String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = "";
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = "";
        L8:
            this(r2, r3);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final boolean c() {
            if (this.a.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == true) goto L8;
        L13:
            return false;
        L8:
            if (this.b.length() <= 0) goto L10;
            boolean r1 = true;
        L11:
            if (r1 == false) goto L13;
            return true;
        L10:
            r1 = false;
            goto L11
        L5:
            r0 = false;
            goto L6
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icons(normal=" + this.a + ", selected=" + this.b + ')';
        }
    }

    static {
        Companion = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NaviItemV5(HomeNaviType r3) {
        this.type = r3;
        this.svga = "";
        this.title = "";
        Object[] r0 = 0 == true ? 1 : 0;
        this.icons = new b(null, r0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ NaviItemV5(HomeNaviType r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @NotNull
    public final b getIcons() {
        return this.icons;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getSvga() {
        return this.svga;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final ColorStateList getTitleColor() {
        return this.titleColor;
    }

    @NotNull
    public final HomeNaviType getType() {
        return this.type;
    }

    public final void setIcons(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.icons = r2;
    }

    public final void setSelected(boolean r2) {
        setValue("selected", Boolean.valueOf(r2));
    }

    public final void setSvga(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("svga", r2);
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("title", r2);
    }

    public final void setTitleColor(@Nullable ColorStateList r1) {
        this.titleColor = r1;
    }

    @NotNull
    public String toString() {
        return "NaviItemV5(type=" + this.type + ", svga='" + this.svga + "', selected=" + this.selected + ')';
    }
}
