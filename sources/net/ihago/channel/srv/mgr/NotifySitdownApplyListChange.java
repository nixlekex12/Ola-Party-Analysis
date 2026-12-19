package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySitdownApplyListChange extends AndroidMessage<NotifySitdownApplyListChange, Builder> {
    public static final ProtoAdapter<NotifySitdownApplyListChange> ADAPTER = null;
    public static final Parcelable.Creator<NotifySitdownApplyListChange> CREATOR = null;
    public static final Integer DEFAULT_CHANGE_FLAG = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_COUNT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer change_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<NotifySitdownApplyListChange, Builder> {
        public int change_flag;
        public String cid;
        public long count;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySitdownApplyListChange build() {
            return new NotifySitdownApplyListChange(this.cid, Integer.valueOf(this.change_flag), Long.valueOf(this.uid), Long.valueOf(this.count), super.buildUnknownFields());
        }

        public Builder change_flag(Integer r1) {
            this.change_flag = r1.intValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifySitdownApplyListChange> r0 = ProtoAdapter.newMessageAdapter(NotifySitdownApplyListChange.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHANGE_FLAG = 0;
        DEFAULT_UID = 0L;
        DEFAULT_COUNT = 0L;
    }

    public NotifySitdownApplyListChange(String r7, Integer r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifySitdownApplyListChange(String r2, Integer r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.change_flag = r3;
        this.uid = r4;
        this.count = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySitdownApplyListChange) == true) goto L8;
        return false;
    L8:
        NotifySitdownApplyListChange r6 = (NotifySitdownApplyListChange) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.change_flag, r6.change_flag) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.count, r6.count) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.change_flag;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.count;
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
        r0.cid = this.cid;
        r0.change_flag = this.change_flag.intValue();
        r0.uid = this.uid.longValue();
        r0.count = this.count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
