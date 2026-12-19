package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SummonTeamReq extends AndroidMessage<SummonTeamReq, Builder> {
    public static final ProtoAdapter<SummonTeamReq> ADAPTER = null;
    public static final Parcelable.Creator<SummonTeamReq> CREATOR = null;
    public static final String DEFAULT_FROM_CID = "";
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_SEAT_NUM = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String from_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gid;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameFieldValue#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<GameFieldValue> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    public static final class Builder extends Message.Builder<SummonTeamReq, Builder> {
        public String from_cid;
        public String gid;
        public List<GameFieldValue> info;
        public int seat_num;
        public String title;

        public Builder() {
            this.info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SummonTeamReq build() {
            return new SummonTeamReq(this.from_cid, Integer.valueOf(this.seat_num), this.title, this.gid, this.info, super.buildUnknownFields());
        }

        public Builder from_cid(String r1) {
            this.from_cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder info(List<GameFieldValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }

        public Builder seat_num(Integer r1) {
            this.seat_num = r1.intValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SummonTeamReq> r0 = ProtoAdapter.newMessageAdapter(SummonTeamReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT_NUM = 0;
    }

    public SummonTeamReq(String r8, Integer r9, String r10, String r11, List<GameFieldValue> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SummonTeamReq(String r2, Integer r3, String r4, String r5, List<GameFieldValue> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.from_cid = r2;
        this.seat_num = r3;
        this.title = r4;
        this.gid = r5;
        this.info = Internal.immutableCopyOf("info", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SummonTeamReq) == true) goto L8;
        return false;
    L8:
        SummonTeamReq r6 = (SummonTeamReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.from_cid, r6.from_cid) == false) goto L21;
        if (Internal.equals(this.seat_num, r6.seat_num) == false) goto L21;
        if (Internal.equals(this.title, r6.title) == false) goto L21;
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (this.info.equals(r6.info) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.from_cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.seat_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.info.hashCode();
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
        r0.from_cid = this.from_cid;
        r0.seat_num = this.seat_num.intValue();
        r0.title = this.title;
        r0.gid = this.gid;
        r0.info = Internal.copyOf(this.info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
