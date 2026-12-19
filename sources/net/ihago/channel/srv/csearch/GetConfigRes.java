package net.ihago.channel.srv.csearch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final String DEFAULT_SEARCH_BOX_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String search_box_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> system_word;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> user_word;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public Result result;
        public String search_box_text;
        public List<String> system_word;
        public List<Tag> tags;
        public List<String> user_word;

        public Builder() {
            this.system_word = Internal.newMutableList();
            this.user_word = Internal.newMutableList();
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.search_box_text, this.system_word, this.user_word, this.tags, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder search_box_text(String r1) {
            this.search_box_text = r1;
            return this;
        }

        public Builder system_word(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.system_word = r1;
            return this;
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder user_word(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_word = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetConfigRes(Result r8, String r9, List<String> r10, List<String> r11, List<Tag> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, String r3, List<String> r4, List<String> r5, List<Tag> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.search_box_text = r3;
        this.system_word = Internal.immutableCopyOf("system_word", r4);
        this.user_word = Internal.immutableCopyOf("user_word", r5);
        this.tags = Internal.immutableCopyOf("tags", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.search_box_text, r6.search_box_text) == false) goto L21;
        if (this.system_word.equals(r6.system_word) == false) goto L21;
        if (this.user_word.equals(r6.user_word) == false) goto L21;
        if (this.tags.equals(r6.tags) == false) goto L21;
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
        String r6 = this.search_box_text;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((r5 + r3) * 37) + this.system_word.hashCode()) * 37) + this.user_word.hashCode()) * 37) + this.tags.hashCode();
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
        r0.search_box_text = this.search_box_text;
        r0.system_word = Internal.copyOf(this.system_word);
        r0.user_word = Internal.copyOf(this.user_word);
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
