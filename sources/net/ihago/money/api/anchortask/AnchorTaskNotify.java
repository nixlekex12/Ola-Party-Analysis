package net.ihago.money.api.anchortask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AnchorTaskNotify extends AndroidMessage<AnchorTaskNotify, Builder> {
    public static final ProtoAdapter<AnchorTaskNotify> ADAPTER = null;
    public static final Parcelable.Creator<AnchorTaskNotify> CREATOR = null;
    public static final NotifyUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.anchortask.EntranceInfo#ADAPTER", tag = 11)
    public final EntranceInfo entrance_info;

    @WireField(adapter = "net.ihago.money.api.anchortask.FansBox#ADAPTER", tag = 16)
    public final FansBox fans_box;

    @WireField(adapter = "net.ihago.money.api.anchortask.GuidePop#ADAPTER", tag = 14)
    public final GuidePop guide_pop;

    @WireField(adapter = "net.ihago.money.api.anchortask.GuideSide#ADAPTER", tag = 15)
    public final GuideSide guide_side;

    @WireField(adapter = "net.ihago.money.api.anchortask.HappyGameStart#ADAPTER", tag = 12)
    public final HappyGameStart happy_game_start;

    @WireField(adapter = "net.ihago.money.api.anchortask.HappyGameStop#ADAPTER", tag = 13)
    public final HappyGameStop happy_game_stop;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.anchortask.NotifyUri#ADAPTER", tag = 2)
    public final NotifyUri uri;

    public static final class Builder extends Message.Builder<AnchorTaskNotify, Builder> {
        private int _uri_value;
        public EntranceInfo entrance_info;
        public FansBox fans_box;
        public GuidePop guide_pop;
        public GuideSide guide_side;
        public HappyGameStart happy_game_start;
        public HappyGameStop happy_game_stop;
        public Header header;
        public NotifyUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AnchorTaskNotify build() {
            return new AnchorTaskNotify(this.header, this.uri, this._uri_value, this.entrance_info, this.happy_game_start, this.happy_game_stop, this.guide_pop, this.guide_side, this.fans_box, super.buildUnknownFields());
        }

        public Builder entrance_info(EntranceInfo r1) {
            this.entrance_info = r1;
            return this;
        }

        public Builder fans_box(FansBox r1) {
            this.fans_box = r1;
            return this;
        }

        public Builder guide_pop(GuidePop r1) {
            this.guide_pop = r1;
            return this;
        }

        public Builder guide_side(GuideSide r1) {
            this.guide_side = r1;
            return this;
        }

        public Builder happy_game_start(HappyGameStart r1) {
            this.happy_game_start = r1;
            return this;
        }

        public Builder happy_game_stop(HappyGameStop r1) {
            this.happy_game_stop = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(NotifyUri r2) {
            this.uri = r2;
            if (r2 == NotifyUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<AnchorTaskNotify> r0 = ProtoAdapter.newMessageAdapter(AnchorTaskNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = NotifyUri.kUriNone;
    }

    public AnchorTaskNotify(Header r12, NotifyUri r13, int r14, EntranceInfo r15, HappyGameStart r16, HappyGameStop r17, GuidePop r18, GuideSide r19, FansBox r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public AnchorTaskNotify(Header r2, NotifyUri r3, int r4, EntranceInfo r5, HappyGameStart r6, HappyGameStop r7, GuidePop r8, GuideSide r9, FansBox r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.entrance_info = r5;
        this.happy_game_start = r6;
        this.happy_game_stop = r7;
        this.guide_pop = r8;
        this.guide_side = r9;
        this.fans_box = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnchorTaskNotify) == true) goto L8;
        return false;
    L8:
        AnchorTaskNotify r6 = (AnchorTaskNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.entrance_info, r6.entrance_info) == false) goto L29;
        if (Internal.equals(this.happy_game_start, r6.happy_game_start) == false) goto L29;
        if (Internal.equals(this.happy_game_stop, r6.happy_game_stop) == false) goto L29;
        if (Internal.equals(this.guide_pop, r6.guide_pop) == false) goto L29;
        if (Internal.equals(this.guide_side, r6.guide_side) == false) goto L29;
        if (Internal.equals(this.fans_box, r6.fans_box) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NotifyUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        EntranceInfo r9 = this.entrance_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        HappyGameStart r12 = this.happy_game_start;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        HappyGameStop r15 = this.happy_game_stop;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        GuidePop r18 = this.guide_pop;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GuideSide r21 = this.guide_side;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        FansBox r24 = this.fans_box;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.entrance_info = this.entrance_info;
        r0.happy_game_start = this.happy_game_start;
        r0.happy_game_stop = this.happy_game_stop;
        r0.guide_pop = this.guide_pop;
        r0.guide_side = this.guide_side;
        r0.fans_box = this.fans_box;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
