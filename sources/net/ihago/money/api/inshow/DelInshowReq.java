package net.ihago.money.api.inshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DelInshowReq extends AndroidMessage<DelInshowReq, Builder> {
    public static final ProtoAdapter<DelInshowReq> ADAPTER = null;
    public static final Parcelable.Creator<DelInshowReq> CREATOR = null;
    public static final Boolean DEFAULT_DEL_HISTORY = null;
    public static final Integer DEFAULT_INSHOW_ID = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean del_history;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer inshow_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<DelInshowReq, Builder> {
        public boolean del_history;
        public int inshow_id;
        public String token;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DelInshowReq build() {
            return new DelInshowReq(this.token, Long.valueOf(this.uid), Integer.valueOf(this.inshow_id), Boolean.valueOf(this.del_history), super.buildUnknownFields());
        }

        public Builder del_history(Boolean r1) {
            this.del_history = r1.booleanValue();
            return this;
        }

        public Builder inshow_id(Integer r1) {
            this.inshow_id = r1.intValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DelInshowReq> r0 = ProtoAdapter.newMessageAdapter(DelInshowReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_INSHOW_ID = 0;
        DEFAULT_DEL_HISTORY = Boolean.FALSE;
    }

    public DelInshowReq(String r7, Long r8, Integer r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DelInshowReq(String r2, Long r3, Integer r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.token = r2;
        this.uid = r3;
        this.inshow_id = r4;
        this.del_history = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DelInshowReq) == true) goto L8;
        return false;
    L8:
        DelInshowReq r6 = (DelInshowReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.inshow_id, r6.inshow_id) == false) goto L19;
        if (Internal.equals(this.del_history, r6.del_history) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.token;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.inshow_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.del_history;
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
        r0.token = this.token;
        r0.uid = this.uid.longValue();
        r0.inshow_id = this.inshow_id.intValue();
        r0.del_history = this.del_history.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
