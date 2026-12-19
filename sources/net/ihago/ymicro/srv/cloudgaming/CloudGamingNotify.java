package net.ihago.ymicro.srv.cloudgaming;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CloudGamingNotify extends AndroidMessage<CloudGamingNotify, Builder> {
    public static final ProtoAdapter<CloudGamingNotify> ADAPTER = null;
    public static final Parcelable.Creator<CloudGamingNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.cloudgaming.GameStatusNotify#ADAPTER", tag = 10)
    public final GameStatusNotify game;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<CloudGamingNotify, Builder> {
        public GameStatusNotify game;
        public Header header;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CloudGamingNotify build() {
            return new CloudGamingNotify(this.header, Integer.valueOf(this.uri), this.game, super.buildUnknownFields());
        }

        public Builder game(GameStatusNotify r1) {
            this.game = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CloudGamingNotify> r0 = ProtoAdapter.newMessageAdapter(CloudGamingNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public CloudGamingNotify(Header r2, Integer r3, GameStatusNotify r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CloudGamingNotify(Header r2, Integer r3, GameStatusNotify r4, ByteString r5) {
        super(ADAPTER, r5);
        this.header = r2;
        this.uri = r3;
        this.game = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CloudGamingNotify) == true) goto L8;
        return false;
    L8:
        CloudGamingNotify r6 = (CloudGamingNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L17;
        if (Internal.equals(this.uri, r6.uri) == false) goto L17;
        if (Internal.equals(this.game, r6.game) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GameStatusNotify r9 = this.game;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.game = this.game;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
