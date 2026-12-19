package com.yy.hiyo.channel.creator.window.family;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class a extends FirstLevelRow {

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private FamilyTheme g;

    public a(@NotNull CreateFamilyInfo r2, @NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r2, "familyInfo");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r5;
        r5.d(r2);
    }

    public /* synthetic */ a(CreateFamilyInfo r1, Context r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    @KvoMethodAnnotation(name = "selectedTheme", sourceClass = CreateFamilyInfo.class, thread = 1)
    private final void onFamilyThemeSelected(com.yy.base.event.core.d r1) {
    }

    public final void a(@Nullable FamilyTheme r1) {
        this.g = r1;
        if (r1 == null) goto L7;
        FamilyThemeInfo r2 = r1.first_type;
        if (r2 == null) goto L7;
        String r3 = r2.name;
    L8:
        if (r3 != null) goto L10;
        r3 = "";
    L10:
        setTitle(r3);
        FamilyTheme r4 = this.g;
        if (r4 == null) goto L15;
        List<FamilyThemeInfo> r5 = r4.second_types;
        if (r5 == null) goto L15;
        boolean r6 = !r5.isEmpty();
    L16:
        setRightIconVisible(r6);
        return;
    L15:
        r6 = false;
    L7:
        r3 = null;
        goto L8
    }
}
