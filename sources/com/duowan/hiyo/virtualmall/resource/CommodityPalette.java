package com.duowan.hiyo.virtualmall.resource;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.globalmetadata.Commodity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class CommodityPalette extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "colors")
    @NotNull
    private List<String> colorList;
    private final long id;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public CommodityPalette(long r1) {
        this.id = r1;
        this.colorList = new ArrayList();
    }

    public static /* synthetic */ CommodityPalette copy$default(CommodityPalette r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        return r0.copy(r1);
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final CommodityPalette copy(long r2) {
        return new CommodityPalette(r2);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof CommodityPalette) == true) goto L9;
        return false;
    L9:
        if (this.id == ((CommodityPalette) r8).id) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final List<String> getColorList() {
        return this.colorList;
    }

    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.id);
    }

    public final void setColorList(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("colors", r2);
    }

    @NotNull
    public String toString() {
        return "CommodityPalette(id=" + this.id + ')';
    }

    public final void update(@NotNull Commodity r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        List<String> r3 = r2.commodity_extend.palette_extend.colors;
        Intrinsics.checkNotNullExpressionValue(r3, "from.commodity_extend.palette_extend.colors");
        setColorList(r3);
    }
}
