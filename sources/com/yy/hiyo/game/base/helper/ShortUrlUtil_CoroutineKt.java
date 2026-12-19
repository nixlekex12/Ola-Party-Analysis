package com.yy.hiyo.game.base.helper;

import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ShortUrlUtil_CoroutineKt {

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.helper.ShortUrlUtil_CoroutineKt$awaitShortUrl$1, reason: invalid class name */
    @DebugMetadata(c = "com.yy.hiyo.game.base.helper.ShortUrlUtil_CoroutineKt", f = "ShortUrlUtil.Coroutine.kt", l = {39}, m = "awaitShortUrl")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(c<? super AnonymousClass1> r1) {
            super(r1);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            Object r3 = ShortUrlUtil_CoroutineKt.awaitShortUrl(null, this);
            if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            return r3;
        L6:
            return Result.m825boximpl(r3);
        }
    }

    public static final /* synthetic */ void access$safeResume(l r0, Object r1) {
        safeResume(r0, r1);
    }

    @Nullable
    public static final Object awaitShortUrl(@NotNull String r4, @NotNull c<? super Result<String>> r5) {
        if ((r5 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        String r7 = (String) r0.L$0;
        n.b(r6);
    L27:
        return ((Result) r6).m835unboximpl();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r6);
        if (r4.length() != 0) goto L17;
        boolean r8 = true;
    L18:
        if (r8 == false) goto L21;
        Result.a r9 = Result.Companion;
        return Result.m826constructorimpl(n.a(new Exception("url is empty")));
    L21:
        r0.L$0 = r4;
        r0.label = 1;
        final m r10 = new m(kotlin.coroutines.intrinsics.a.c(r0), 1);
        r10.B();
        ShortUrlUtil.getShortUrl(r4, new ShortUrlUtil_CoroutineKt$awaitShortUrl$2$1(r10));
        r6 = r10.v();
        if (r6 != kotlin.coroutines.intrinsics.a.d()) goto L24;
        e.c(r0);
    L24:
        if (r6 != r2) goto L27;
        return r2;
    L17:
        r8 = false;
    L7:
        r0 = new AnonymousClass1(r5);
        goto L8
    }

    private static final <T> void safeResume(l<? super T> r1, T r2) {
        if (r1.a() == false) goto L6;
        r1.resumeWith(Result.m826constructorimpl(r2));
        return;
    }
}
