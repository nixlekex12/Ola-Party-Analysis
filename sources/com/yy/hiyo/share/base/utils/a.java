package com.yy.hiyo.share.base.utils;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2314a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.share.base.utils.a$a, reason: collision with other inner class name */
    public static final class C2314a {
        private C2314a() {
        }

        public /* synthetic */ C2314a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "type");
            switch(r4.hashCode()) {
                case -1655966961: goto L31;
                case -1530663951: goto L27;
                case -386266821: goto L25;
                case 97331: goto L22;
                case 3165170: goto L18;
                case 138064630: goto L13;
                case 573843632: goto L9;
                case 1778929693: goto L6;
                default: goto L38;
            };
        L25:
            r4.equals("video_list_guest");
            return "";
        L38:
            return "";
        L6:
            if (r4.equals("team_up_room") == false) goto L39;
        L20:
            String r2 = x0.k(R.string.short_tips_game_tag);
            String r5 = "{\n                    Re…me_tag)\n                }";
        L34:
            Intrinsics.checkNotNullExpressionValue(r2, r5);
            return r2;
        L39:
            return "";
        L9:
            if (r4.equals("live_channel") == false) goto L40;
            int r6 = R.string.short_tips_live_room_tag;
        L16:
            String r3 = x0.k(r6);
            Intrinsics.checkNotNullExpressionValue(r3, "{\n                    Re…om_tag)\n                }");
            return r3;
        L40:
            return "";
        L13:
            if (r4.equals("voice_channel") == false) goto L41;
            r6 = R.string.short_tips_voice_room_tag;
            goto L16
        L41:
            return "";
        L18:
            if (r4.equals("game") == true) goto L20;
            return "";
        L22:
            if (r4.equals("bbs") == false) goto L43;
            r2 = x0.k(R.string.short_tips_share_ktv_music_list);
            r5 = "{\n                    Re…c_list)\n                }";
            goto L34
        L43:
            return "";
        L27:
            if (r4.equals("text_channel") == false) goto L44;
            r2 = x0.k(R.string.short_tips_group_tag);
            r5 = "{\n                    Re…up_tag)\n                }";
            goto L34
        L44:
            return "";
        L31:
            if (r4.equals("activity") == false) goto L45;
            r2 = x0.k(R.string.short_tips_link_tag);
            r5 = "{\n                    Re…nk_tag)\n                }";
            goto L34
        L45:
            return "";
        }
    }

    static {
        a = new C2314a(null);
    }
}
