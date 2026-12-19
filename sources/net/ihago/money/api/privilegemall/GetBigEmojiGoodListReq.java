package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBigEmojiGoodListReq extends AndroidMessage<GetBigEmojiGoodListReq, Builder> {
    public static final ProtoAdapter<GetBigEmojiGoodListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBigEmojiGoodListReq> CREATOR = null;
    public static final String DEFAULT_SEQUENCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> tab_ids;

    public static final class Builder extends Message.Builder<GetBigEmojiGoodListReq, Builder> {
        public String sequence;
        public List<Long> tab_ids;

        public Builder() {
            this.tab_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBigEmojiGoodListReq build() {
            return new GetBigEmojiGoodListReq(this.sequence, this.tab_ids, super.buildUnknownFields());
        }

        public Builder sequence(String r1) {
            this.sequence = r1;
            return this;
        }

        public Builder tab_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.tab_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBigEmojiGoodListReq> r0 = ProtoAdapter.newMessageAdapter(GetBigEmojiGoodListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBigEmojiGoodListReq(String r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetBigEmojiGoodListReq(String r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sequence = r2;
        this.tab_ids = Internal.immutableCopyOf("tab_ids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBigEmojiGoodListReq) == true) goto L8;
        return false;
    L8:
        GetBigEmojiGoodListReq r6 = (GetBigEmojiGoodListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L15;
        if (this.tab_ids.equals(r6.tab_ids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sequence;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.tab_ids.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence;
        r0.tab_ids = Internal.copyOf(this.tab_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
