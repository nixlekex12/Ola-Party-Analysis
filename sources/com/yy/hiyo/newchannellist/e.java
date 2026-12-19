package com.yy.hiyo.newchannellist;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    public static final com.yy.hiyo.dyres.inner.d g = null;
    public static final com.yy.hiyo.dyres.inner.d h = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> i;
    private static final Object j = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        public int a(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.dyres.inner.d r1, com.yy.hiyo.dyres.inner.d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new com.yy.hiyo.dyres.inner.d("newchannellist", "channel_decorate_ktv.png", "b7e129ab6abb53c0e6f13185ee66f381", "https://o-static.ihago.net/cdyres/b7e129ab6abb53c0e6f13185ee66f381/channel_decorate_ktv.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("newchannellist", "channel_preview_event_bg.png", "b25befa0bed579c27bab86480558640b", "https://o-static.ihago.net/cdyres/b25befa0bed579c27bab86480558640b/channel_preview_event_bg.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("newchannellist", "icon_channel_chat_start.webp", "a22acb4748a98672d48ea0eb78b94742", "https://o-static.ihago.net/cdyres/a22acb4748a98672d48ea0eb78b94742/icon_channel_chat_start.webp", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("newchannellist", "quckjoin_ktv_icon.png", "c33a098308b15c01b9472a75062822fe", "https://o-static.ihago.net/cdyres/c33a098308b15c01b9472a75062822fe/quckjoin_ktv_icon.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("newchannellist", "quickjoin_date_icon.png", "b8edae9d4e4f56b199a9d8a04f313f10", "https://o-static.ihago.net/cdyres/b8edae9d4e4f56b199a9d8a04f313f10/quickjoin_date_icon.png", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("newchannellist", "room_frame_demo.svga", "d45e7876a0837bd7e3acc7517f4eee13", "https://o-static.ihago.net/cdyres/d45e7876a0837bd7e3acc7517f4eee13/room_frame_demo.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("newchannellist", "room_frame_demo_square.svga", "c23b8bf4f523f7f6143575ef2b7bf5b1", "https://o-static.ihago.net/cdyres/c23b8bf4f523f7f6143575ef2b7bf5b1/room_frame_demo_square.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("NewChannelList", "svga_follow_in_room_live.svga", "92a167e6b4d127e05b2380592607a493", "https://o-static.ihago.net/cdyres/92a167e6b4d127e05b2380592607a493/svga_follow_in_room_live.svga", 0, 0);
        j = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new e());
    }

    private e() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (i != null) goto L15;
        Object r0 = j;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (i != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        i = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return i;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "newchannellist";
    }
}
