package com.yy.hiyo.translate;

import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.live.party.R;
import com.yy.base.cache.e;
import com.yy.base.cache.g;
import com.yy.base.cache.h;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.translate.base.data.bean.JTransTextData;
import com.yy.weight.span.ChainSpan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.base.api.translate.TranslateReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
public final class TranslateService implements com.yy.hiyo.translate.base.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final Pattern d = null;

    @NotNull
    private final e<JTransTextData> a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends e.c<JTransTextData> {
        b() {
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ JTransTextData b(h r1) {
            return d(r1);
        }

        @Nullable
        public JTransTextData d(@NotNull h r4) {
            Intrinsics.checkNotNullParameter(r4, "cacheKey");
            Object r1 = r4.b(0);
            Intrinsics.checkNotNullExpressionValue(r1, "cacheKey.keyAt(0)");
            Object r5 = r4.b(1);
            Intrinsics.checkNotNullExpressionValue(r5, "cacheKey.keyAt(1)");
            return new JTransTextData((String) r1, (String) r5);
        }
    }

    static {
        c = new a(null);
        Pattern r0 = Pattern.compile("^@([^@\\s]*)\\s", 2);
        Intrinsics.checkNotNullExpressionValue(r0, "compile(\"^@([^@\\\\s]*)\\\\s…Pattern.CASE_INSENSITIVE)");
        d = r0;
    }

    public TranslateService() {
        e<JTransTextData> r0 = g.a(new g.a().b(JTransTextData.class).d(TJ.FLAG_FORCESSE3).a(new b()));
        Intrinsics.checkNotNullExpressionValue(r0, "buildCache(JCacheBuilder…        }\n            }))");
        this.a = r0;
        this.b = k.b(TranslateService$mData$2.INSTANCE);
    }

    public static final /* synthetic */ void b(TranslateService r0, String r1, String r2, Function1 r3) {
        r0.c(r1, r2, r3);
    }

    private final void c(String r5, String r6, Function1<? super Spannable, Unit> r7) {
        ChainSpan.b.c(ChainSpan.h, null, 1, null).w(r5, new Object[]{new ForegroundColorSpan(x0.b(R.color.channel_chat_text_link))}).append(r6).h(r7);
    }

    private final Pair<String, String> d(String r4) {
        Matcher r0 = d.matcher(r4);
        if (r0.find() == false) goto L5;
        String r1 = r0.group();
    L7:
        if (TextUtils.isEmpty(r1) == true) goto L9;
        Intrinsics.e(r1);
        r4 = kotlin.text.h.U0(r4, r1, null, 2, null);
    L9:
        String r5 = EmojiManager.INSTANCE.removeTextEmoji(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "INSTANCE.removeTextEmoji(requestText)");
        return new Pair(r5, r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.translate.base.a
    @NotNull
    public JTransTextData W9(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "originText");
        Intrinsics.checkNotNullParameter(r5, "targetLang");
        JTransTextData r6 = this.a.m(h.a(new Object[]{r4, r5}));
        Intrinsics.checkNotNullExpressionValue(r6, "mTransTextDataCache.get(…(originText, targetLang))");
        return r6;
    }

    @Override // com.yy.hiyo.translate.base.a
    public void wo(@NotNull String r5, @NotNull String r6, @Nullable final com.yy.hiyo.translate.base.callback.a r7) {
        Intrinsics.checkNotNullParameter(r5, "originText");
        Intrinsics.checkNotNullParameter(r6, "targetLang");
        final JTransTextData r0 = W9(r5, r6);
        if (r0.isTranslated() == false) goto L6;
        if (r7 == null) goto L13;
        r7.a(r0, true);
        return;
    L13:
        return;
    L6:
        r0.setValue("transState", 1);
        Pair<String, String> r8 = d(r5);
        String r1 = r8.getFirst();
        if (p1.E(r1) == true) goto L9;
        final String r9 = r8.getSecond();
        TranslateReq r2 = new TranslateReq(r1, r6);
        r.o().M(r2, new TranslateService$translate$1(r9, this, r0, r7));
        return;
    L9:
        r0.setValue("transText", "");
        r0.setValue("transState", 2);
        if (r7 == null) goto L16;
        r7.a(r0, false);
        return;
    }
}
