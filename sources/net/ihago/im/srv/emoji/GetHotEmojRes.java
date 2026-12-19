package net.ihago.im.srv.emoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHotEmojRes extends AndroidMessage<GetHotEmojRes, Builder> {
    public static final ProtoAdapter<GetHotEmojRes> ADAPTER = null;
    public static final Parcelable.Creator<GetHotEmojRes> CREATOR = null;
    public static final Boolean DEFAULT_SHOWHOTEMOJI = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.im.srv.emoji.HotEmoji#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<HotEmoji> items;

    @WireField(adapter = "common.Page#ADAPTER", tag = 12)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean showHotEmoji;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer version;

    public static final class Builder extends Message.Builder<GetHotEmojRes, Builder> {
        public List<HotEmoji> items;
        public Page page;
        public Result result;
        public boolean showHotEmoji;
        public int version;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHotEmojRes build() {
            return new GetHotEmojRes(this.result, Boolean.valueOf(this.showHotEmoji), Integer.valueOf(this.version), this.items, this.page, super.buildUnknownFields());
        }

        public Builder items(List<HotEmoji> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder showHotEmoji(Boolean r1) {
            this.showHotEmoji = r1.booleanValue();
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHotEmojRes> r0 = ProtoAdapter.newMessageAdapter(GetHotEmojRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOWHOTEMOJI = Boolean.FALSE;
        DEFAULT_VERSION = 0;
    }

    public GetHotEmojRes(Result r8, Boolean r9, Integer r10, List<HotEmoji> r11, Page r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetHotEmojRes(Result r2, Boolean r3, Integer r4, List<HotEmoji> r5, Page r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.showHotEmoji = r3;
        this.version = r4;
        this.items = Internal.immutableCopyOf("items", r5);
        this.page = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHotEmojRes) == true) goto L8;
        return false;
    L8:
        GetHotEmojRes r6 = (GetHotEmojRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.showHotEmoji, r6.showHotEmoji) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (this.items.equals(r6.items) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.showHotEmoji;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.items.hashCode()) * 37;
        Page r12 = this.page;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.result = this.result;
        r0.showHotEmoji = this.showHotEmoji.booleanValue();
        r0.version = this.version.intValue();
        r0.items = Internal.copyOf(this.items);
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
