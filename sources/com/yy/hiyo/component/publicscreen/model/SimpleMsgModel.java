package com.yy.hiyo.component.publicscreen.model;

import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.newcomerguide.WhiteUserLabelReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class SimpleMsgModel implements com.yy.hiyo.component.publicscreen.model.a {

    @NotNull
    private static final a c = null;

    @NotNull
    private final net.ihago.money.api.newcomerguide.a a;

    @NotNull
    private final NewUserTagData b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public SimpleMsgModel() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.newcomerguide.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.money.api.newcomerguide.a) ((l) r1);
        this.b = new NewUserTagData();
    }

    @Override // com.yy.hiyo.component.publicscreen.model.a
    public void Ge() {
        net.ihago.money.api.newcomerguide.a r0 = this.a;
        WhiteUserLabelReq r1 = new WhiteUserLabelReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.a(r1).a().a(new SimpleMsgModel$requestWhiteUserLabel$1(this)).a(SimpleMsgModel$requestWhiteUserLabel$2.INSTANCE);
    }

    @Override // com.yy.hiyo.component.publicscreen.model.a
    @NotNull
    public NewUserTagData getData() {
        return this.b;
    }
}
