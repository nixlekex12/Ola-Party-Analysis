package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPacketInfoRes extends AndroidMessage<GetPacketInfoRes, Builder> {
    public static final ProtoAdapter<GetPacketInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPacketInfoRes> CREATOR = null;
    public static final Integer DEFAULT_GOT_DIAMONDS = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer got_diamonds;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketInfo#ADAPTER", tag = 3)
    public final PacketInfo packet_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "net.ihago.money.api.redpacket.ShareInfo#ADAPTER", tag = 5)
    public final ShareInfo share_info;

    @WireField(adapter = "net.ihago.money.api.redpacket.WinnerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<WinnerInfo> winners;

    public static final class Builder extends Message.Builder<GetPacketInfoRes, Builder> {
        public int got_diamonds;
        public PacketInfo packet_info;
        public Result result;
        public long sequence;
        public ShareInfo share_info;
        public List<WinnerInfo> winners;

        public Builder() {
            this.winners = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPacketInfoRes build() {
            return new GetPacketInfoRes(this.result, Long.valueOf(this.sequence), this.packet_info, this.winners, this.share_info, Integer.valueOf(this.got_diamonds), super.buildUnknownFields());
        }

        public Builder got_diamonds(Integer r1) {
            this.got_diamonds = r1.intValue();
            return this;
        }

        public Builder packet_info(PacketInfo r1) {
            this.packet_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder share_info(ShareInfo r1) {
            this.share_info = r1;
            return this;
        }

        public Builder winners(List<WinnerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.winners = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPacketInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPacketInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_GOT_DIAMONDS = 0;
    }

    public GetPacketInfoRes(Result r9, Long r10, PacketInfo r11, List<WinnerInfo> r12, ShareInfo r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetPacketInfoRes(Result r2, Long r3, PacketInfo r4, List<WinnerInfo> r5, ShareInfo r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.sequence = r3;
        this.packet_info = r4;
        this.winners = Internal.immutableCopyOf("winners", r5);
        this.share_info = r6;
        this.got_diamonds = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPacketInfoRes) == true) goto L8;
        return false;
    L8:
        GetPacketInfoRes r6 = (GetPacketInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.packet_info, r6.packet_info) == false) goto L23;
        if (this.winners.equals(r6.winners) == false) goto L23;
        if (Internal.equals(this.share_info, r6.share_info) == false) goto L23;
        if (Internal.equals(this.got_diamonds, r6.got_diamonds) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PacketInfo r9 = this.packet_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.winners.hashCode()) * 37;
        ShareInfo r12 = this.share_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.got_diamonds;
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.packet_info = this.packet_info;
        r0.winners = Internal.copyOf(this.winners);
        r0.share_info = this.share_info;
        r0.got_diamonds = this.got_diamonds.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
