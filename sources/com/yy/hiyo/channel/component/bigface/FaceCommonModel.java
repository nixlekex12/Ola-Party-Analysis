package com.yy.hiyo.channel.component.bigface;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.room.api.bigemoji.BCInfo;
import net.ihago.room.api.bigemoji.SendRequest;
import net.ihago.room.api.bigemoji.SendResponse;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final enum FaceCommonModel extends Enum<FaceCommonModel> {
    private static final /* synthetic */ FaceCommonModel[] $VALUES = null;
    public static final FaceCommonModel INSTANCE = null;
    private boolean hadReadData;
    private List<FaceDbBean> mCacheFb;
    private Map<String, List<r<FaceDbBean>>> pendingCallbackList;

    class a implements u<List<FaceDbBean>> {
        final /* synthetic */ r a;
        final /* synthetic */ String b;
        final /* synthetic */ FaceCommonModel c;

        a(FaceCommonModel r1, r r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.component.bigface.u
        public void a() {
            this.c.requestFromServe(this.b, this.a);
        }

        public void b(List<FaceDbBean> r3) {
            if (r3 == null) goto L7;
            r r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r3);
        L6:
            FaceCommonModel.access$000(this.c).clear();
            FaceCommonModel.access$000(this.c).addAll(r3);
            FaceCommonModel.access$102(this.c, true);
            FaceCommonModel.access$200(this.c);
        L7:
            this.c.requestFromServe(this.b, this.a);
        }

        @Override // com.yy.hiyo.channel.component.bigface.u
        public /* bridge */ /* synthetic */ void onSuccess(List<FaceDbBean> r1) {
            b(r1);
        }
    }

    class b implements com.yy.appbase.callback.b<List<FaceDbBean>> {
        final /* synthetic */ r a;
        final /* synthetic */ FaceCommonModel b;

        b(FaceCommonModel r1, r r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<FaceDbBean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            r r4 = this.a;
            if (r4 == null) goto L6;
            r4.a();
            return;
        }

        public void a(List<FaceDbBean> r1, Object... r2) {
            r r3 = this.a;
            if (r3 == null) goto L6;
            r3.onSuccess(r1);
            return;
        }
    }

    class c implements com.yy.appbase.data.j.l<FaceDbBean> {
        final /* synthetic */ u a;
        final /* synthetic */ FaceCommonModel b;

        c(FaceCommonModel r1, u r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<FaceDbBean> r5) {
            int r1 = 0;
            if (r5 != null) goto L5;
        L14:
            com.yy.base.logger.m.l("FTVoiceRoomFaceModel", " 大表情 requestDbFaceData no data", new Object[0]);
            this.a.a();
            return;
        L5:
            if (r5.size() <= 0) goto L14;
            com.yy.base.logger.m.l("FTVoiceRoomFaceModel", " 大表情 requestDbFaceData have data", new Object[0]);
        L8:
            if (r1 >= r5.size()) goto L13;
            FaceDbBean r0 = r5.get(r1);
            String r2 = r0.getRandomResult();
            if (TextUtils.isEmpty(r2) == true) goto L12;
            r0.setRandoms(com.yy.hiyo.bigface.base.a.a.c(r2));
        L12:
            r1 = r1 + 1;
            goto L8
        L13:
            this.a.onSuccess(r5);
        }
    }

    class d extends com.yy.hiyo.proto.callback.k<SendResponse> {
        final /* synthetic */ r g;
        final /* synthetic */ FaceCommonModel h;

        d(FaceCommonModel r1, String r2, r r3) {
            this.h = r1;
            this.g = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((SendResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            r r3 = this.g;
            if (r3 == null) goto L6;
            r3.a();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((SendResponse) r1);
        }

        public void x(@Nullable SendResponse r5) {
            super.v(r5);
            com.yy.base.logger.m.l("FTVoiceRoomFaceModel", "发送表情 onResponse", new Object[0]);
            if (r5 == null) goto L13;
            BCInfo r6 = r5.bcinfo;
            if (r6 == null) goto L9;
            com.yy.base.logger.m.l("FTVoiceRoomFaceModel", "发送表情 onSelected", new Object[0]);
            r r0 = this.g;
            if (r0 == null) goto L14;
            r0.onSuccess(r6);
            return;
        L14:
            return;
        L9:
            com.yy.base.logger.m.l("FTVoiceRoomFaceModel", "发送表情 onFail", new Object[0]);
            r r7 = this.g;
            if (r7 == null) goto L16;
            r7.a();
            return;
        L16:
            return;
        }
    }

    static {
        FaceCommonModel r0 = new FaceCommonModel("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new FaceCommonModel[]{r0};
    }

    private FaceCommonModel(String r1, int r2) {
        super(r1, r2);
        this.mCacheFb = new CopyOnWriteArrayList();
        this.hadReadData = false;
    }

    static /* synthetic */ List access$000(FaceCommonModel r0) {
        return r0.mCacheFb;
    }

    static /* synthetic */ boolean access$102(FaceCommonModel r0, boolean r1) {
        r0.hadReadData = r1;
        return r1;
    }

    static /* synthetic */ void access$200(FaceCommonModel r0) {
        r0.checkPendingCallback();
    }

    private void checkPendingCallback() {
        Map<String, List<r<FaceDbBean>>> r0 = this.pendingCallbackList;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<Map.Entry<String, List<r<FaceDbBean>>>> r1 = r0.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L14;
        Map.Entry<String, List<r<FaceDbBean>>> r2 = r1.next();
        List<r<FaceDbBean>> r3 = r2.getValue();
        String r4 = r2.getKey();
        if (com.yy.base.utils.r.f(r3) == true) goto L7;
        Iterator<r<FaceDbBean>> r5 = r3.iterator();
    L12:
        if (r5.hasNext() == false) goto L7;
        getCacheFaceDb(r4, r5.next());
        goto L12
    L14:
        this.pendingCallbackList.clear();
    }

    private void requestDbFaceData(u<List<FaceDbBean>> r4, String r5) {
        com.yy.base.logger.m.l("FTVoiceRoomFaceModel", " 大表情 requestDbFaceData", new Object[0]);
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).uc(FaceDbBean.class);
        if (r0 == null) goto L5;
        r0.F(new c(this, r4));
        return;
    L5:
        com.yy.base.logger.m.l("FTVoiceRoomFaceModel", " 大表情 box is null", new Object[0]);
    }

    private void updateFaceDb(List<FaceDbBean> r5) {
        com.yy.base.logger.m.l("FTVoiceRoomFaceModel", "更新数据库 changeToFaceDbBean", new Object[0]);
        com.yy.appbase.data.j r1 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).uc(FaceDbBean.class);
        if (r1 == null) goto L5;
        r1.w();
        r1.V(r5, true);
        return;
    L5:
        com.yy.base.logger.m.l("FTVoiceRoomFaceModel", "更新数据库 box is null", new Object[0]);
    }

    private void updateLocalVersion(String r3) {
        com.yy.appbase.account.a.a().putString("face_version", r3);
    }

    public static FaceCommonModel valueOf(String r1) {
        return (FaceCommonModel) Enum.valueOf(FaceCommonModel.class, r1);
    }

    public static FaceCommonModel[] values() {
        return (FaceCommonModel[]) $VALUES.clone();
    }

    public FaceDbBean getCacheFaceDb(String r5) {
        if (p1.E(r5) == false) goto L5;
        return null;
    L5:
        FaceDbBean r0 = ((com.yy.hiyo.bigface.b) ServiceManagerProxy.getService(com.yy.hiyo.bigface.b.class)).Su(r5);
        if (r0 == null) goto L8;
        return r0;
    L8:
        Iterator<FaceDbBean> r1 = this.mCacheFb.iterator();
    L10:
        if (r1.hasNext() == false) goto L16;
        FaceDbBean r2 = r1.next();
        if (r2 == null) goto L10;
        if (r5.equals(r2.getFaceId()) == false) goto L10;
        return r2;
    L16:
        return null;
    }

    public void getCacheFaceDb(String r3, r<FaceDbBean> r4) {
        if (p1.E(r3) == false) goto L8;
        if (r4 == null) goto L33;
        r4.a();
        return;
    L33:
        return;
    L8:
        if (this.mCacheFb.isEmpty() == false) goto L15;
        if (this.hadReadData == false) goto L15;
        if (r4 == null) goto L34;
        r4.a();
        return;
    L34:
        return;
    L15:
        if (this.mCacheFb.isEmpty() == true) goto L17;
        FaceDbBean r5 = getCacheFaceDb(r3);
        if (r5 == null) goto L30;
        if (r4 == null) goto L36;
        r4.onSuccess(r5);
        return;
    L36:
        return;
    L30:
        if (r4 == null) goto L38;
        r4.a();
        return;
    L38:
        return;
    L17:
        if (this.pendingCallbackList != null) goto L19;
        this.pendingCallbackList = new ConcurrentHashMap();
    L19:
        List<r<FaceDbBean>> r0 = this.pendingCallbackList.get(r3);
        if (r0 != null) goto L23;
        r0 = new ArrayList();
        this.pendingCallbackList.put(r3, r0);
    L23:
        if (r0.contains(r4) == true) goto L35;
        r0.add(r4);
        return;
    }

    public void requestFaceData(r<List<FaceDbBean>> r2, String r3) {
        requestDbFaceData(new a(this, r2, r3), r3);
    }

    void requestFromServe(String r4, r<List<FaceDbBean>> r5) {
        com.yy.hiyo.bigface.b r0 = (com.yy.hiyo.bigface.b) ServiceManagerProxy.getService(com.yy.hiyo.bigface.b.class);
        if (r0 == null) goto L6;
        r0.L8(r4, false, new b(this, r5));
        return;
    }

    public void sendFace(r<BCInfo> r4, FaceDbBean r5, String r6) {
        com.yy.base.logger.m.l("FTVoiceRoomFaceModel", "发送表情", new Object[0]);
        SendRequest r7 = new SendRequest.Builder().id(r5.getFaceId()).build();
        com.yy.hiyo.proto.r.o().N(r6, r7, new d(this, "发送表情", r4));
    }
}
