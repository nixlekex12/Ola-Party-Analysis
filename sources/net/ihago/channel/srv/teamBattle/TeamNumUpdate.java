package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TeamNumUpdate extends AndroidMessage<TeamNumUpdate, Builder> {
    public static final ProtoAdapter<TeamNumUpdate> ADAPTER = null;
    public static final Parcelable.Creator<TeamNumUpdate> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long num;

    public static final class Builder extends Message.Builder<TeamNumUpdate, Builder> {
        public String cid;
        public long num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamNumUpdate build() {
            return new TeamNumUpdate(this.cid, Long.valueOf(this.num), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamNumUpdate> r0 = ProtoAdapter.newMessageAdapter(TeamNumUpdate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NUM = 0L;
    }

    public TeamNumUpdate(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TeamNumUpdate(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.num = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamNumUpdate) == true) goto L8;
        return false;
    L8:
        TeamNumUpdate r6 = (TeamNumUpdate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (Internal.equals(this.num, r6.num) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.num;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.num = this.num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
