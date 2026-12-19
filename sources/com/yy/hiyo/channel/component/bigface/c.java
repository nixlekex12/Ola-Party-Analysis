package com.yy.hiyo.channel.component.bigface;

import com.yy.appbase.data.FaceDbBean;
import java.util.List;
import net.ihago.room.api.bigemoji.BCInfo;

/* JADX INFO: loaded from: classes6.dex */
public class c implements s {
    private t a;

    class a implements r<List<FaceDbBean>> {
        final /* synthetic */ q a;
        final /* synthetic */ c b;

        a(c r1, q r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.bigface.r
        public void a() {
            if (c.c(this.b) == null) goto L5;
            c.c(this.b).P3();
        L5:
            q r0 = this.a;
            if (r0 == null) goto L9;
            r0.a();
            return;
        }

        public void b(List<FaceDbBean> r2) {
            if (com.yy.base.utils.r.f(r2) == false) goto L5;
            return;
        L5:
            if (c.c(this.b) == null) goto L7;
            c.c(this.b).setData(r2);
        L7:
            q r0 = this.a;
            if (r0 == null) goto L12;
            r0.onSuccess(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.bigface.r
        public /* bridge */ /* synthetic */ void onSuccess(List<FaceDbBean> r1) {
            b(r1);
        }
    }

    class b implements r<BCInfo> {
        final /* synthetic */ q a;
        final /* synthetic */ c b;

        b(c r1, q r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.bigface.r
        public void a() {
            q r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        public void b(BCInfo r2) {
            q r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.bigface.r
        public /* bridge */ /* synthetic */ void onSuccess(BCInfo r1) {
            b(r1);
        }
    }

    public c() {
    }

    static /* synthetic */ t c(c r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.component.bigface.s
    public void a(t r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.component.bigface.s
    public void b(String r3, q<List<FaceDbBean>> r4) {
        FaceCommonModel.INSTANCE.requestFaceData(new a(this, r4), r3);
    }

    public FaceDbBean d(String r2) {
        return FaceCommonModel.INSTANCE.getCacheFaceDb(r2);
    }

    public void e(String r2, r<FaceDbBean> r3) {
        FaceCommonModel.INSTANCE.getCacheFaceDb(r2, r3);
    }

    public void f(FaceDbBean r3, String r4, q<BCInfo> r5) {
        o.l().s(r3);
        FaceCommonModel.INSTANCE.sendFace(new b(this, r5), r3, r4);
    }
}
