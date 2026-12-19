package com.yy.hiyo.channel.plugins.general.guide;

import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.family.base.GuideFeature;
import com.yy.hiyo.channel.plugins.family.base.j;
import com.yy.hiyo.channel.plugins.family.base.p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyLevelTaskFeature extends GuideFeature {

    @NotNull
    private final String e;

    public FamilyLevelTaskFeature(@NotNull final String r14) {
        Intrinsics.checkNotNullParameter(r14, "cid");
        String r0 = x0.k(R.string.family_level_task_guide_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(com.yy.hiyo.ch…y_level_task_guide_title)");
        String r1 = x0.k(R.string.family_level_task_guide_content);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(com.yy.hiyo.ch…level_task_guide_content)");
        String r3 = x0.k(R.string.family_level_task_guide_next);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.family_level_task_guide_next)");
        super(new j(r0, r1, r3, true), new p(w0.d(2), w0.d(10), w0.d(15), 0.0f, null, 24, null), null, new AnonymousClass1(r14), 4, null);
        this.e = r14;
    }
}
