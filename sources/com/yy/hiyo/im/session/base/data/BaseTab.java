package com.yy.hiyo.im.session.base.data;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class BaseTab extends com.yy.base.event.kvo.e {

    @NotNull
    private static final int[] BG_ARRAY = null;

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String iconUrl;

    @KvoFieldAnnotation(name = "kvo_tab_is_select")
    private boolean isSelect;

    @Nullable
    private com.yy.hiyo.im.session.base.interfaces.g pageView;

    @NotNull
    private final j randomIcon$delegate;

    @NotNull
    private RedPoint redPoint;

    @NotNull
    private String text;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type CHANNEL = null;
        public static final Type CHAT = null;
        public static final Type DISCOVER = null;
        public static final Type ROOM = null;
        public static final Type TEMP_CHANNEL = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{CHAT, CHANNEL, DISCOVER, TEMP_CHANNEL, ROOM};
        }

        static {
            CHAT = new Type("CHAT", 0);
            CHANNEL = new Type("CHANNEL", 1);
            DISCOVER = new Type("DISCOVER", 2);
            TEMP_CHANNEL = new Type("TEMP_CHANNEL", 3);
            ROOM = new Type("ROOM", 4);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @DrawableRes
        public final int a() {
            return BaseTab.access$getBG_ARRAY$cp()[Random.Default.nextInt(BaseTab.access$getBG_ARRAY$cp().length)];
        }
    }

    static {
        Companion = new a(null);
        BG_ARRAY = new int[]{R.drawable.bg_im_tab_random_blue, R.drawable.bg_im_tab_random_green, R.drawable.bg_im_tab_random_org, R.drawable.bg_im_tab_random_pink, R.drawable.bg_im_tab_random_purple, R.drawable.bg_im_tab_random_yellow};
    }

    public BaseTab() {
        this.text = "";
        this.randomIcon$delegate = k.b(BaseTab$randomIcon$2.INSTANCE);
        this.redPoint = new RedPoint();
    }

    public static final /* synthetic */ int[] access$getBG_ARRAY$cp() {
        return BG_ARRAY;
    }

    @NotNull
    public abstract com.yy.hiyo.im.session.base.interfaces.g createPageView(@NotNull Context r1);

    public abstract int getDefaultIconRes();

    @Nullable
    public String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final com.yy.hiyo.im.session.base.interfaces.g getPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (this.pageView != null) goto L5;
        this.pageView = createPageView(r2);
    L5:
        com.yy.hiyo.im.session.base.interfaces.g r3 = this.pageView;
        Intrinsics.e(r3);
        return r3;
    }

    public final int getRandomIcon() {
        return ((Number) this.randomIcon$delegate.getValue()).intValue();
    }

    @NotNull
    public final RedPoint getRedPoint() {
        return this.redPoint;
    }

    @NotNull
    public String getText() {
        return this.text;
    }

    @NotNull
    public abstract Type getType();

    public final boolean isSelect() {
        return this.isSelect;
    }

    public void onDataClear() {
    }

    public final void onViewDestroy() {
        com.yy.hiyo.im.session.base.interfaces.g r0 = this.pageView;
        if (r0 == null) goto L19;
        Intrinsics.e(r0);
        View r1 = r0.getView();
        if (r1.getParent() != null) goto L7;
    L15:
        com.yy.hiyo.im.session.base.interfaces.g r2 = this.pageView;
        Intrinsics.e(r2);
        r2.onDestroy();
        this.pageView = null;
        return;
    L7:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r3 = r1.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r3).removeView(r1);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    public void setIconUrl(@Nullable String r1) {
        this.iconUrl = r1;
    }

    public final void setRedPoint(@NotNull RedPoint r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.redPoint = r2;
    }

    public final void setSelect(boolean r2) {
        setValue("kvo_tab_is_select", Boolean.valueOf(r2));
    }

    public void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.text = r2;
    }
}
