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
public final class GrabPacketRes extends AndroidMessage<GrabPacketRes, Builder> {
    public static final ProtoAdapter<GrabPacketRes> ADAPTER = null;
    public static final Parcelable.Creator<GrabPacketRes> CREATOR = null;
    public static final Boolean DEFAULT_CUR_GOT = null;
    public static final Integer DEFAULT_DIAMONDS = null;
    public static final Boolean DEFAULT_LAST_GOT = null;
    public static final GrabOrigin DEFAULT_ORIGIN = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _origin_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean cur_got;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean last_got;

    @WireField(adapter = "net.ihago.money.api.redpacket.GrabOrigin#ADAPTER", tag = 3)
    public final GrabOrigin origin;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketInfo#ADAPTER", tag = 7)
    public final PacketInfo packet_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "net.ihago.money.api.redpacket.ShareInfo#ADAPTER", tag = 9)
    public final ShareInfo share_info;

    @WireField(adapter = "net.ihago.money.api.redpacket.WinnerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<WinnerInfo> winners;

    public static final class Builder extends Message.Builder<GrabPacketRes, Builder> {
        private int _origin_value;
        public boolean cur_got;
        public int diamonds;
        public boolean last_got;
        public GrabOrigin origin;
        public PacketInfo packet_info;
        public Result result;
        public long sequence;
        public ShareInfo share_info;
        public List<WinnerInfo> winners;

        public Builder() {
            this.winners = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._origin_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GrabPacketRes build() {
            return new GrabPacketRes(this.result, Long.valueOf(this.sequence), this.origin, this._origin_value, Boolean.valueOf(this.cur_got), Boolean.valueOf(this.last_got), Integer.valueOf(this.diamonds), this.packet_info, this.winners, this.share_info, super.buildUnknownFields());
        }

        public Builder cur_got(Boolean r1) {
            this.cur_got = r1.booleanValue();
            return this;
        }

        public Builder diamonds(Integer r1) {
            this.diamonds = r1.intValue();
            return this;
        }

        public Builder last_got(Boolean r1) {
            this.last_got = r1.booleanValue();
            return this;
        }

        public Builder origin(GrabOrigin r2) {
            this.origin = r2;
            if (r2 == GrabOrigin.UNRECOGNIZED) goto L5;
            this._origin_value = r2.getValue();
        L5:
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
        ProtoAdapter<GrabPacketRes> r0 = ProtoAdapter.newMessageAdapter(GrabPacketRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_ORIGIN = GrabOrigin.PacketRain;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_CUR_GOT = r1;
        DEFAULT_LAST_GOT = r1;
        DEFAULT_DIAMONDS = 0;
    }

    public GrabPacketRes(Result r13, Long r14, GrabOrigin r15, int r16, Boolean r17, Boolean r18, Integer r19, PacketInfo r20, List<WinnerInfo> r21, ShareInfo r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GrabPacketRes(Result r2, Long r3, GrabOrigin r4, int r5, Boolean r6, Boolean r7, Integer r8, PacketInfo r9, List<WinnerInfo> r10, ShareInfo r11, ByteString r12) {
        super(ADAPTER, r12);
        DEFAULT_ORIGIN.getValue();
        this.result = r2;
        this.sequence = r3;
        this.origin = r4;
        this._origin_value = r5;
        this.cur_got = r6;
        this.last_got = r7;
        this.diamonds = r8;
        this.packet_info = r9;
        this.winners = Internal.immutableCopyOf("winners", r10);
        this.share_info = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GrabPacketRes) == true) goto L8;
        return false;
    L8:
        GrabPacketRes r6 = (GrabPacketRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L31;
        if (Internal.equals(this.origin, r6.origin) == false) goto L31;
        if (Internal.equals(Integer.valueOf(this._origin_value), Integer.valueOf(r6._origin_value)) == false) goto L31;
        if (Internal.equals(this.cur_got, r6.cur_got) == false) goto L31;
        if (Internal.equals(this.last_got, r6.last_got) == false) goto L31;
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L31;
        if (Internal.equals(this.packet_info, r6.packet_info) == false) goto L31;
        if (this.winners.equals(r6.winners) == false) goto L31;
        if (Internal.equals(this.share_info, r6.share_info) == false) goto L31;
        return true;
    }

    public final int getOriginValue() {
        return this._origin_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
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
        GrabOrigin r9 = this.origin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._origin_value) * 37;
        Boolean r12 = this.cur_got;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.last_got;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.diamonds;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PacketInfo r21 = this.packet_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.winners.hashCode()) * 37;
        ShareInfo r24 = this.share_info;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L37:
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
        r0.origin = this.origin;
        Builder.access$002(r0, this._origin_value);
        r0.cur_got = this.cur_got.booleanValue();
        r0.last_got = this.last_got.booleanValue();
        r0.diamonds = this.diamonds.intValue();
        r0.packet_info = this.packet_info;
        r0.winners = Internal.copyOf(this.winners);
        r0.share_info = this.share_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
