package com.yy.socialplatform.platform.common.ad;

import android.view.ViewGroup;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final enum AdLayoutType extends Enum<AdLayoutType> {
    private static final /* synthetic */ AdLayoutType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final AdLayoutType GAME_CARD = null;
    public static final AdLayoutType GAME_LOADING_BANNER = null;
    public static final AdLayoutType MEDIUM_BANNER = null;
    public static final AdLayoutType PORTRAIT_RECTANGLE = null;
    public static final AdLayoutType SMALL_BANNER = null;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final AdLayoutType a(@NotNull ViewGroup r3) {
            Intrinsics.checkNotNullParameter(r3, "container");
            Object r0 = r3.getTag();
            if ((r0 instanceof String) == false) goto L5;
            String r1 = (String) r0;
        L6:
            if (r1 != null) goto L8;
            r1 = "";
        L8:
            AdLayoutType r2 = b(r1);
            if (r2 == null) goto L11;
            return r2;
        L11:
            if (r3.getLayoutParams().width <= (w0.i() / 2)) goto L21;
            if (r3.getLayoutParams().height <= 0) goto L19;
            if (r3.getLayoutParams().height >= (r3.getLayoutParams().width / 2)) goto L19;
            return AdLayoutType.GAME_CARD;
        L19:
            return AdLayoutType.MEDIUM_BANNER;
        L21:
            return AdLayoutType.SMALL_BANNER;
        L5:
            r1 = null;
            goto L6
        }

        @Nullable
        public final AdLayoutType b(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "type");
            AdLayoutType[] r0 = AdLayoutType.values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            AdLayoutType r3 = r0[r2];
            if (Intrinsics.c(r3.name(), r6) == true) goto L12;
            r2 = r2 + 1;
            goto L3
        L12:
            return r3;
        L8:
            return null;
        }
    }

    private static final /* synthetic */ AdLayoutType[] $values() {
        return new AdLayoutType[]{SMALL_BANNER, PORTRAIT_RECTANGLE, GAME_CARD, MEDIUM_BANNER, GAME_LOADING_BANNER};
    }

    static {
        SMALL_BANNER = new AdLayoutType("SMALL_BANNER", 0);
        PORTRAIT_RECTANGLE = new AdLayoutType("PORTRAIT_RECTANGLE", 1);
        GAME_CARD = new AdLayoutType("GAME_CARD", 2);
        MEDIUM_BANNER = new AdLayoutType("MEDIUM_BANNER", 3);
        GAME_LOADING_BANNER = new AdLayoutType("GAME_LOADING_BANNER", 4);
        $VALUES = $values();
        Companion = new a(null);
    }

    private AdLayoutType(String r1, int r2) {
        super(r1, r2);
    }

    public static AdLayoutType valueOf(String r1) {
        return (AdLayoutType) Enum.valueOf(AdLayoutType.class, r1);
    }

    public static AdLayoutType[] values() {
        return (AdLayoutType[]) $VALUES.clone();
    }
}
