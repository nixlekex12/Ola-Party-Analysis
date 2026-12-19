package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InviteFansReq extends AndroidMessage<InviteFansReq, Builder> {
    public static final ProtoAdapter<InviteFansReq> ADAPTER = null;
    public static final Parcelable.Creator<InviteFansReq> CREATOR = null;
    public static final Integer DEFAULT_COUNT = null;
    public static final Integer DEFAULT_PATH = null;
    public static final String DEFAULT_PID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pid;

    public static final class Builder extends Message.Builder<InviteFansReq, Builder> {
        public int count;
        public int path;
        public String pid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InviteFansReq build() {
            return new InviteFansReq(this.pid, Integer.valueOf(this.count), Integer.valueOf(this.path), super.buildUnknownFields());
        }

        public Builder count(Integer r1) {
            this.count = r1.intValue();
            return this;
        }

        public Builder path(Integer r1) {
            this.path = r1.intValue();
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InviteFansReq> r0 = ProtoAdapter.newMessageAdapter(InviteFansReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT = 0;
        DEFAULT_PATH = 0;
    }

    public InviteFansReq(String r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public InviteFansReq(String r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.pid = r2;
        this.count = r3;
        this.path = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InviteFansReq) == true) goto L8;
        return false;
    L8:
        InviteFansReq r6 = (InviteFansReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.pid, r6.pid) == false) goto L17;
        if (Internal.equals(this.count, r6.count) == false) goto L17;
        if (Internal.equals(this.path, r6.path) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.path;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pid = this.pid;
        r0.count = this.count.intValue();
        r0.path = this.path.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
