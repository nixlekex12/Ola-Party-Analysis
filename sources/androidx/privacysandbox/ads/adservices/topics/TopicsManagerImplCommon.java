package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresExtension;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import androidx.core.os.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
@RequiresExtension
@RestrictTo
@SourceDebugExtension
public class TopicsManagerImplCommon extends d {

    @NotNull
    private final TopicsManager b;

    public TopicsManagerImplCommon(@NotNull TopicsManager r2) {
        Intrinsics.checkNotNullParameter(r2, "mTopicsManager");
        this.b = r2;
    }

    public static final /* synthetic */ TopicsManager b(TopicsManagerImplCommon r0) {
        return r0.b;
    }

    @RequiresPermission
    @DoNotInline
    static /* synthetic */ Object e(TopicsManagerImplCommon r4, a r5, kotlin.coroutines.c<? super b> r6) {
        if ((r6 instanceof TopicsManagerImplCommon$getTopics$1) == false) goto L7;
        TopicsManagerImplCommon$getTopics$1 r0 = (TopicsManagerImplCommon$getTopics$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r4 = (TopicsManagerImplCommon) r0.L$0;
        n.b(r7);
    L18:
        return r4.d((GetTopicsResponse) r7);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r7);
        GetTopicsRequest r8 = r4.c(r5);
        r0.L$0 = r4;
        r0.label = 1;
        r7 = r4.f(r8, r0);
        if (r7 != r2) goto L18;
        return r2;
    L7:
        r0 = new TopicsManagerImplCommon$getTopics$1(r4, r6);
        goto L8
    }

    @RequiresPermission
    private final Object f(GetTopicsRequest r5, kotlin.coroutines.c<? super GetTopicsResponse> r6) {
        m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
        r0.B();
        b(this).getTopics(r5, new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
        Object r7 = r0.v();
        if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r6);
    L5:
        return r7;
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.d
    @RequiresPermission
    @DoNotInline
    @Nullable
    public Object a(@NotNull a r1, @NotNull kotlin.coroutines.c<? super b> r2) {
        return e(this, r1, r2);
    }

    @NotNull
    public GetTopicsRequest c(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "request");
        GetTopicsRequest r3 = new GetTopicsRequest.Builder().setAdsSdkName(r2.a()).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder()\n            .s…ame)\n            .build()");
        return r3;
    }

    @NotNull
    public final b d(@NotNull GetTopicsResponse r10) {
        Intrinsics.checkNotNullParameter(r10, "response");
        ArrayList r0 = new ArrayList();
        Iterator<Topic> r11 = r10.getTopics().iterator();
    L4:
        if (r11.hasNext() == false) goto L7;
        Topic r1 = r11.next();
        r0.add(new c(r1.getTaxonomyVersion(), r1.getModelVersion(), r1.getTopicId()));
        goto L4
    L7:
        return new b(r0);
    }
}
