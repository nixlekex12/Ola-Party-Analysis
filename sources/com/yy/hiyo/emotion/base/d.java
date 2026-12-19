package com.yy.hiyo.emotion.base;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.emotion.base.customemoji.CustomEmojiTab;
import com.yy.hiyo.emotion.base.customemoji.i;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.emotion.base.emoji.j;
import com.yy.hiyo.emotion.base.gif.GifEventHandler;
import com.yy.hiyo.emotion.base.gif.widget.q;
import com.yy.hiyo.emotion.base.hotemoji.HotEmojiTab;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.h;
import net.ihago.im.srv.emoji.GetHotEmojReq;
import net.ihago.im.srv.emoji.GetHotEmojRes;
import net.ihago.im.srv.emoji.HotEmoji;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d a = null;
    private static int b;

    @NotNull
    private static final List<com.yy.hiyo.emotion.base.hotemoji.a> c = null;
    private static boolean d;

    public static final class a implements j {

        @NotNull
        private final EditText a;

        @Nullable
        private final f b;

        public a(@NotNull EditText r2, @Nullable f r3) {
            Intrinsics.checkNotNullParameter(r2, "attachEditText");
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.emotion.base.emoji.j
        public void a(@NotNull com.yy.hiyo.emotion.base.emoji.a r8) {
            Intrinsics.checkNotNullParameter(r8, "emoji");
            InputFilter[] r0 = this.a.getFilters();
            boolean r1 = false;
            if (r0 != null) goto L5;
        L16:
            int r2 = -1;
        L17:
            int r3 = this.a.getSelectionStart();
            Editable r4 = this.a.getEditableText();
            SpannableString r5 = EmojiManager.INSTANCE.getNewEmojiImage(r8.a());
            if (r5 != null) goto L20;
        L21:
            r1 = true;
        L22:
            if (r1 == true) goto L27;
            if (r2 <= 0) goto L27;
            if ((r5.length() + r3) <= r2) goto L27;
            return;
        L27:
            if (r3 >= 0) goto L29;
        L32:
            r4.append(r5);
        L33:
            f r6 = this.b;
            if (r6 == null) goto L40;
            r6.a(r8);
            return;
        L40:
            return;
        L29:
            if (r3 >= r4.length()) goto L32;
            r4.insert(r3, r5);
            goto L33
        L20:
            if (r5.length() != 0) goto L22;
        L5:
            if (r0.length != 0) goto L7;
            boolean r7 = true;
        L9:
            if ((!r7) == false) goto L16;
            Iterator r9 = h.a(r0);
        L12:
            if (r9.hasNext() == false) goto L16;
            InputFilter r10 = (InputFilter) r9.next();
            if ((r10 instanceof InputFilter.LengthFilter) == false) goto L12;
            r2 = ((InputFilter.LengthFilter) r10).getMax();
            goto L17
        L7:
            r7 = false;
            goto L9
        }
    }

    public static final class b implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ Context a;
        final /* synthetic */ i b;

        b(Context r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @NotNull
        public View a(@NotNull ViewGroup r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "container");
            CustomEmojiTab r3 = new CustomEmojiTab(this.a);
            r3.xc(this.b);
            r3.wc();
            return r3;
        }
    }

    public static final class c implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ Context a;
        final /* synthetic */ j b;

        c(Context r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @NotNull
        public View a(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            return new com.yy.hiyo.emotion.base.emoji.i(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.d$d, reason: collision with other inner class name */
    public static final class C1808d implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ GifEventHandler a;
        final /* synthetic */ com.yy.hiyo.emotion.base.gif.d b;
        final /* synthetic */ Context c;

        C1808d(GifEventHandler r1, com.yy.hiyo.emotion.base.gif.d r2, Context r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @NotNull
        public View a(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            com.yy.hiyo.emotion.base.gif.a r4 = com.yy.hiyo.emotion.base.gif.e.a.a(this.a, this.b);
            return new q(this.c, r4);
        }
    }

    public static final class e implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ Context a;
        final /* synthetic */ com.yy.hiyo.emotion.base.hotemoji.c b;

        e(Context r1, com.yy.hiyo.emotion.base.hotemoji.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @NotNull
        public View a(@NotNull ViewGroup r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "container");
            HotEmojiTab r3 = new HotEmojiTab(this.a);
            r3.lc(this.b);
            r3.jc();
            return r3;
        }
    }

    public interface f {
        void a(@NotNull com.yy.hiyo.emotion.base.emoji.a r1);
    }

    public static final class g extends k<GetHotEmojRes> {
        final /* synthetic */ com.yy.base.callback.a<List<com.yy.hiyo.emotion.base.hotemoji.a>> g;

        g(com.yy.base.callback.a<List<com.yy.hiyo.emotion.base.hotemoji.a>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetHotEmojRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("requestHotEmoji", "onError,[reason:" + r3 + ", code:" + r4 + "] ", new Object[0]);
            this.g.onResponse(d.a.j());
            d.b(false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetHotEmojRes) r1, r2, r4);
        }

        public void x(@NotNull GetHotEmojRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            m.l("requestHotEmoji", "onResponse,[message:" + r4 + ", code:" + r5 + ", msg:" + r7 + "] ", new Object[0]);
            if (r5 != 0) goto L11;
            Boolean r6 = r4.showHotEmoji;
            Intrinsics.checkNotNullExpressionValue(r6, "message.showHotEmoji");
            if (r6.booleanValue() == false) goto L10;
            Iterator<HotEmoji> r8 = r4.items.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            com.yy.hiyo.emotion.base.hotemoji.a r9 = com.yy.hiyo.emotion.base.hotemoji.a.a(r8.next());
            List<com.yy.hiyo.emotion.base.hotemoji.a> r10 = d.a.j();
            Intrinsics.checkNotNullExpressionValue(r9, "hotEmoji");
            r10.add(r9);
        L10:
            d.a(1);
        L11:
            this.g.onResponse(d.a.j());
            d.b(false);
        }
    }

    static {
        a = new d();
        c = new ArrayList();
    }

    private d() {
    }

    public static final /* synthetic */ void a(int r0) {
        b = r0;
    }

    public static final /* synthetic */ void b(boolean r0) {
        d = r0;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.c c(@NotNull Context r3, @NotNull i r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "uiCallback");
        return new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.tab_custom_emjio).d("tab_custom_emjio").e(new b(r3, r4)).a();
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.c d(@NotNull Context r3, @Nullable j r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.ww_emoji_emotion_icon).d("ww_emoji_emotion_icon").e(new c(r3, r4)).a();
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.c e(@NotNull Context r3, @Nullable GifEventHandler r4, @Nullable com.yy.hiyo.emotion.base.gif.d r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.tab_gif).d("tab_gif").e(new C1808d(r4, r5, r3)).a();
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.c f(@NotNull Context r3, @NotNull com.yy.hiyo.emotion.base.hotemoji.c r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "uiCallback");
        return new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.hot_emoji_icon).d("hot_emoji_icon").e(new e(r3, r4)).a();
    }

    @JvmOverloads
    @NotNull
    public final a g(@NotNull EditText r2, @Nullable f r3) {
        Intrinsics.checkNotNullParameter(r2, "editText");
        return new a(r2, r3);
    }

    public final int h(int r1, int r2) {
        return r1 | (r2 << 16);
    }

    public final int i(@Nullable String r9) {
        if (r9 != null) goto L11;
        return 0;
    L11:
        List r10 = kotlin.text.h.J0(r9, new String[]{":"}, false, 0, 6, null);     // Catch: Exception -> L10
        if (r10.size() != 2) goto L13;
        return h(Integer.parseInt((String) r10.get(0)), Integer.parseInt((String) r10.get(1)));
    L13:
        return 0;
    L14:
        return 0;
    }

    @NotNull
    public final List<com.yy.hiyo.emotion.base.hotemoji.a> j() {
        return c;
    }

    public final void k(@NotNull com.yy.base.callback.a<List<com.yy.hiyo.emotion.base.hotemoji.a>> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (d == false) goto L6;
        return;
    L6:
        if (b != 1) goto L8;
        r5.onResponse(c);
        return;
    L8:
        d = true;
        Page r0 = new Page.Builder().limit(-1L).offset(-1L).build();
        GetHotEmojReq r1 = new GetHotEmojReq.Builder().page(r0).build();
        r.o().M(r1, new g(r5));
    }
}
