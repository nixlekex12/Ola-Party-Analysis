package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EmojiPush extends AndroidMessage<EmojiPush, Builder> {
    public static final ProtoAdapter<EmojiPush> ADAPTER = null;
    public static final Parcelable.Creator<EmojiPush> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.api.bigemoji.BCInfo#ADAPTER", tag = 11)
    public final BCInfo bcinfo;

    @WireField(adapter = "net.ihago.room.api.bigemoji.EmojiChangeNotify#ADAPTER", tag = 20)
    public final EmojiChangeNotify emoji_change_notify;

    @WireField(adapter = "net.ihago.room.api.bigemoji.GotEmojiPopNotify#ADAPTER", tag = 21)
    public final GotEmojiPopNotify got_emoji_pop_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.api.bigemoji.RouletteNotify#ADAPTER", tag = 12)
    public final RouletteNotify roulette_notify;

    @WireField(adapter = "net.ihago.room.api.bigemoji.RoundPannelNotify#ADAPTER", tag = 13)
    public final RoundPannelNotify round_pannel_notify;

    @WireField(adapter = "net.ihago.room.api.bigemoji.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<EmojiPush, Builder> {
        private int _uri_value;
        public BCInfo bcinfo;
        public EmojiChangeNotify emoji_change_notify;
        public GotEmojiPopNotify got_emoji_pop_notify;
        public Header header;
        public RouletteNotify roulette_notify;
        public RoundPannelNotify round_pannel_notify;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder bcinfo(BCInfo r1) {
            this.bcinfo = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EmojiPush build() {
            return new EmojiPush(this.header, this.uri, this._uri_value, this.bcinfo, this.roulette_notify, this.round_pannel_notify, this.emoji_change_notify, this.got_emoji_pop_notify, super.buildUnknownFields());
        }

        public Builder emoji_change_notify(EmojiChangeNotify r1) {
            this.emoji_change_notify = r1;
            return this;
        }

        public Builder got_emoji_pop_notify(GotEmojiPopNotify r1) {
            this.got_emoji_pop_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder roulette_notify(RouletteNotify r1) {
            this.roulette_notify = r1;
            return this;
        }

        public Builder round_pannel_notify(RoundPannelNotify r1) {
            this.round_pannel_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<EmojiPush> r0 = ProtoAdapter.newMessageAdapter(EmojiPush.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public EmojiPush(Header r11, Uri r12, int r13, BCInfo r14, RouletteNotify r15, RoundPannelNotify r16, EmojiChangeNotify r17, GotEmojiPopNotify r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public EmojiPush(Header r2, Uri r3, int r4, BCInfo r5, RouletteNotify r6, RoundPannelNotify r7, EmojiChangeNotify r8, GotEmojiPopNotify r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.bcinfo = r5;
        this.roulette_notify = r6;
        this.round_pannel_notify = r7;
        this.emoji_change_notify = r8;
        this.got_emoji_pop_notify = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EmojiPush) == true) goto L8;
        return false;
    L8:
        EmojiPush r6 = (EmojiPush) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L27;
        if (Internal.equals(this.bcinfo, r6.bcinfo) == false) goto L27;
        if (Internal.equals(this.roulette_notify, r6.roulette_notify) == false) goto L27;
        if (Internal.equals(this.round_pannel_notify, r6.round_pannel_notify) == false) goto L27;
        if (Internal.equals(this.emoji_change_notify, r6.emoji_change_notify) == false) goto L27;
        if (Internal.equals(this.got_emoji_pop_notify, r6.got_emoji_pop_notify) == false) goto L27;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        BCInfo r9 = this.bcinfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RouletteNotify r12 = this.roulette_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoundPannelNotify r15 = this.round_pannel_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        EmojiChangeNotify r18 = this.emoji_change_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        GotEmojiPopNotify r21 = this.got_emoji_pop_notify;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.bcinfo = this.bcinfo;
        r0.roulette_notify = this.roulette_notify;
        r0.round_pannel_notify = this.round_pannel_notify;
        r0.emoji_change_notify = this.emoji_change_notify;
        r0.got_emoji_pop_notify = this.got_emoji_pop_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
