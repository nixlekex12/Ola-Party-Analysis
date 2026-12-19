package net.ihago.channel.srv.csearch;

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
public final class SearchWordRes extends AndroidMessage<SearchWordRes, Builder> {
    public static final ProtoAdapter<SearchWordRes> ADAPTER = null;
    public static final Parcelable.Creator<SearchWordRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> system_word;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> user_word;

    public static final class Builder extends Message.Builder<SearchWordRes, Builder> {
        public Page page;
        public Result result;
        public List<String> system_word;
        public List<String> user_word;

        public Builder() {
            this.system_word = Internal.newMutableList();
            this.user_word = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchWordRes build() {
            return new SearchWordRes(this.result, this.page, this.system_word, this.user_word, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder system_word(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.system_word = r1;
            return this;
        }

        public Builder user_word(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_word = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SearchWordRes> r0 = ProtoAdapter.newMessageAdapter(SearchWordRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SearchWordRes(Result r7, Page r8, List<String> r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SearchWordRes(Result r2, Page r3, List<String> r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.system_word = Internal.immutableCopyOf("system_word", r4);
        this.user_word = Internal.immutableCopyOf("user_word", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchWordRes) == true) goto L8;
        return false;
    L8:
        SearchWordRes r6 = (SearchWordRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.system_word.equals(r6.system_word) == false) goto L19;
        if (this.user_word.equals(r6.user_word) == false) goto L19;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.system_word.hashCode()) * 37) + this.user_word.hashCode();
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
        r0.page = this.page;
        r0.system_word = Internal.copyOf(this.system_word);
        r0.user_word = Internal.copyOf(this.user_word);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
