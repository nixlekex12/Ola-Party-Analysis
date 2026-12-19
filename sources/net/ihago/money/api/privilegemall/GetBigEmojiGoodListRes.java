package net.ihago.money.api.privilegemall;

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
public final class GetBigEmojiGoodListRes extends AndroidMessage<GetBigEmojiGoodListRes, Builder> {
    public static final ProtoAdapter<GetBigEmojiGoodListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBigEmojiGoodListRes> CREATOR = null;
    public static final String DEFAULT_SEQUENCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sequence;

    @WireField(adapter = "net.ihago.money.api.privilegemall.BigEmojiTabGoodsList#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<BigEmojiTabGoodsList> tab_list;

    public static final class Builder extends Message.Builder<GetBigEmojiGoodListRes, Builder> {
        public Result result;
        public String sequence;
        public List<BigEmojiTabGoodsList> tab_list;

        public Builder() {
            this.tab_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBigEmojiGoodListRes build() {
            return new GetBigEmojiGoodListRes(this.result, this.sequence, this.tab_list, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(String r1) {
            this.sequence = r1;
            return this;
        }

        public Builder tab_list(List<BigEmojiTabGoodsList> r1) {
            Internal.checkElementsNotNull(r1);
            this.tab_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBigEmojiGoodListRes> r0 = ProtoAdapter.newMessageAdapter(GetBigEmojiGoodListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBigEmojiGoodListRes(Result r2, String r3, List<BigEmojiTabGoodsList> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetBigEmojiGoodListRes(Result r2, String r3, List<BigEmojiTabGoodsList> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.sequence = r3;
        this.tab_list = Internal.immutableCopyOf("tab_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBigEmojiGoodListRes) == true) goto L8;
        return false;
    L8:
        GetBigEmojiGoodListRes r6 = (GetBigEmojiGoodListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (this.tab_list.equals(r6.tab_list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sequence;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.tab_list.hashCode();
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
        r0.result = this.result;
        r0.sequence = this.sequence;
        r0.tab_list = Internal.copyOf(this.tab_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
