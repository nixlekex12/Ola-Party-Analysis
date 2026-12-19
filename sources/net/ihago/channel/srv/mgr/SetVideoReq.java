package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetVideoReq extends AndroidMessage<SetVideoReq, Builder> {
    public static final ProtoAdapter<SetVideoReq> ADAPTER = null;
    public static final Parcelable.Creator<SetVideoReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    public static final Integer DEFAULT_VIDEO_BAN = null;
    public static final Integer DEFAULT_VIDEO_CLOSE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer video_ban;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer video_close;

    public static final class Builder extends Message.Builder<SetVideoReq, Builder> {
        public String cid;
        public int seat;
        public long uid;
        public int video_ban;
        public int video_close;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetVideoReq build() {
            return new SetVideoReq(this.cid, Integer.valueOf(this.video_ban), Integer.valueOf(this.video_close), Long.valueOf(this.uid), Integer.valueOf(this.seat), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder video_ban(Integer r1) {
            this.video_ban = r1.intValue();
            return this;
        }

        public Builder video_close(Integer r1) {
            this.video_close = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetVideoReq> r0 = ProtoAdapter.newMessageAdapter(SetVideoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VIDEO_BAN = 0;
        DEFAULT_VIDEO_CLOSE = 0;
        DEFAULT_UID = 0L;
        DEFAULT_SEAT = 0;
    }

    public SetVideoReq(String r8, Integer r9, Integer r10, Long r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SetVideoReq(String r2, Integer r3, Integer r4, Long r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.video_ban = r3;
        this.video_close = r4;
        this.uid = r5;
        this.seat = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetVideoReq) == true) goto L8;
        return false;
    L8:
        SetVideoReq r6 = (SetVideoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.video_ban, r6.video_ban) == false) goto L21;
        if (Internal.equals(this.video_close, r6.video_close) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.seat, r6.seat) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.video_ban;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.video_close;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.seat;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.video_ban = this.video_ban.intValue();
        r0.video_close = this.video_close.intValue();
        r0.uid = this.uid.longValue();
        r0.seat = this.seat.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
