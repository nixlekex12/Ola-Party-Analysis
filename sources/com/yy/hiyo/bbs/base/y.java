package com.yy.hiyo.bbs.base;

import com.live.party.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    @NotNull
    public static final a d = null;
    private int a;
    private int b;
    private int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final y a(@NotNull com.yy.hiyo.share.base.a r4) {
            Intrinsics.checkNotNullParameter(r4, "shareChannel");
            int r0 = 0;
            switch(r4.b()) {
                case 0: goto L14;
                case 1: goto L13;
                case 2: goto L12;
                case 3: goto L11;
                case 4: goto L4;
                case 5: goto L10;
                case 6: goto L9;
                case 7: goto L4;
                case 8: goto L4;
                case 9: goto L8;
                case 10: goto L7;
                case 11: goto L6;
                case 12: goto L4;
                case 13: goto L5;
                default: goto L4;
            };
        L4:
            int r5 = 0;
            int r1 = 0;
        L16:
            return new y(r0, r5, r1);
        L5:
            r0 = R.drawable.share_native;
            r5 = 13;
            r1 = R.string.friends;
            goto L16
        L6:
            r0 = R.drawable.ico_share_zalo;
            r5 = 11;
            r1 = R.string.share_platform_zalo;
            goto L16
        L7:
            r0 = R.drawable.selector_share_copylink;
            r5 = 10;
            r1 = R.string.title_share_copy_link;
            goto L16
        L8:
            r0 = R.drawable.share_vk_icon_selector;
            r5 = 9;
            r1 = R.string.share_platform_vk;
            goto L16
        L9:
            r0 = R.drawable.share_messenger_icon_selector;
            r5 = 6;
            r1 = R.string.share_platform_messenger;
            goto L16
        L10:
            r0 = R.drawable.share_facebook_icon_selector;
            r5 = 5;
            r1 = R.string.share_platform_facebook;
            goto L16
        L11:
            r0 = R.drawable.share_ins_icon_selector;
            r5 = 3;
            r1 = R.string.share_platform_instagram;
            goto L16
        L12:
            r0 = R.drawable.share_whatspp_icon_selector;
            r5 = 2;
            r1 = R.string.share_platform_whatsapp;
            goto L16
        L13:
            r0 = R.drawable.share_line_icon_selector;
            r5 = 1;
            r1 = R.string.share_platform_line;
            goto L16
        L14:
            r1 = R.string.share_platform_other;
            r5 = 0;
            r0 = R.drawable.selector_share_others;
            goto L16
        }
    }

    static {
        d = new a(null);
    }

    public y(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }
}
