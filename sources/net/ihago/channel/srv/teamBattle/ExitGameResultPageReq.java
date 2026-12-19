package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ExitGameResultPageReq extends AndroidMessage<ExitGameResultPageReq, Builder> {
    public static final ProtoAdapter<ExitGameResultPageReq> ADAPTER = null;
    public static final Parcelable.Creator<ExitGameResultPageReq> CREATOR = null;
    public static final Long DEFAULT_EXITUID = null;
    public static final String DEFAULT_ROOMID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long exitUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String roomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<ExitGameResultPageReq, Builder> {
        public long exitUid;
        public String roomId;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExitGameResultPageReq build() {
            return new ExitGameResultPageReq(this.uids, Long.valueOf(this.exitUid), this.roomId, super.buildUnknownFields());
        }

        public Builder exitUid(Long r3) {
            this.exitUid = r3.longValue();
            return this;
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ExitGameResultPageReq> r0 = ProtoAdapter.newMessageAdapter(ExitGameResultPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXITUID = 0L;
    }

    public ExitGameResultPageReq(List<Long> r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ExitGameResultPageReq(List<Long> r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.exitUid = r3;
        this.roomId = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExitGameResultPageReq) == true) goto L8;
        return false;
    L8:
        ExitGameResultPageReq r6 = (ExitGameResultPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L17;
        if (Internal.equals(this.exitUid, r6.exitUid) == false) goto L17;
        if (Internal.equals(this.roomId, r6.roomId) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Long r2 = this.exitUid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.roomId;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.exitUid = this.exitUid.longValue();
        r0.roomId = this.roomId;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
