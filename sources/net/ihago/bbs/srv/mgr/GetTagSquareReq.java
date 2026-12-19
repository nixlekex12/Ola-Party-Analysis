package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTagSquareReq extends AndroidMessage<GetTagSquareReq, Builder> {
    public static final ProtoAdapter<GetTagSquareReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTagSquareReq> CREATOR = null;
    public static final String DEFAULT_LABEL_ID_1ST = "";
    public static final Integer DEFAULT_SCENE = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String label_id_1st;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer scene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tab_type;

    public static final class Builder extends Message.Builder<GetTagSquareReq, Builder> {
        public String label_id_1st;
        public Page page;
        public int scene;
        public int tab_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTagSquareReq build() {
            return new GetTagSquareReq(Integer.valueOf(this.tab_type), this.page, Integer.valueOf(this.scene), this.label_id_1st, super.buildUnknownFields());
        }

        public Builder label_id_1st(String r1) {
            this.label_id_1st = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder scene(Integer r1) {
            this.scene = r1.intValue();
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTagSquareReq> r0 = ProtoAdapter.newMessageAdapter(GetTagSquareReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_TYPE = 0;
        DEFAULT_SCENE = 0;
    }

    public GetTagSquareReq(Integer r7, Page r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetTagSquareReq(Integer r2, Page r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.tab_type = r2;
        this.page = r3;
        this.scene = r4;
        this.label_id_1st = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTagSquareReq) == true) goto L8;
        return false;
    L8:
        GetTagSquareReq r6 = (GetTagSquareReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.scene, r6.scene) == false) goto L19;
        if (Internal.equals(this.label_id_1st, r6.label_id_1st) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tab_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.scene;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.label_id_1st;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_type = this.tab_type.intValue();
        r0.page = this.page;
        r0.scene = this.scene.intValue();
        r0.label_id_1st = this.label_id_1st;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
