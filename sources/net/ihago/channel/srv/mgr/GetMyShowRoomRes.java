package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMyShowRoomRes extends AndroidMessage<GetMyShowRoomRes, Builder> {
    public static final ProtoAdapter<GetMyShowRoomRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMyShowRoomRes> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CID_3D = "";
    public static final Long DEFAULT_SHOW_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cid_3d;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long show_uid;

    public static final class Builder extends Message.Builder<GetMyShowRoomRes, Builder> {
        public String cid;
        public String cid_3d;
        public Result result;
        public long show_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMyShowRoomRes build() {
            return new GetMyShowRoomRes(this.result, this.cid, Long.valueOf(this.show_uid), this.cid_3d, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cid_3d(String r1) {
            this.cid_3d = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_uid(Long r3) {
            this.show_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMyShowRoomRes> r0 = ProtoAdapter.newMessageAdapter(GetMyShowRoomRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_UID = 0L;
    }

    public GetMyShowRoomRes(Result r7, String r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetMyShowRoomRes(Result r2, String r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.cid = r3;
        this.show_uid = r4;
        this.cid_3d = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMyShowRoomRes) == true) goto L8;
        return false;
    L8:
        GetMyShowRoomRes r6 = (GetMyShowRoomRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.show_uid, r6.show_uid) == false) goto L19;
        if (Internal.equals(this.cid_3d, r6.cid_3d) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.show_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid_3d;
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
        r0.result = this.result;
        r0.cid = this.cid;
        r0.show_uid = this.show_uid.longValue();
        r0.cid_3d = this.cid_3d;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
