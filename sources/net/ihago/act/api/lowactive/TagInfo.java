package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TagInfo extends AndroidMessage<TagInfo, Builder> {
    public static final ProtoAdapter<TagInfo> ADAPTER = null;
    public static final Parcelable.Creator<TagInfo> CREATOR = null;
    public static final Integer DEFAULT_INDEX = null;
    public static final Boolean DEFAULT_IS_SAME = null;
    public static final TagType DEFAULT_TAG_TYPE = null;
    public static final String DEFAULT_TXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _tag_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> after_txts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_same;

    @WireField(adapter = "net.ihago.act.api.lowactive.TagType#ADAPTER", tag = 1)
    public final TagType tag_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String txt;

    public static final class Builder extends Message.Builder<TagInfo, Builder> {
        private int _tag_type_value;
        public List<String> after_txts;
        public int index;
        public boolean is_same;
        public TagType tag_type;
        public String txt;

        public Builder() {
            this.after_txts = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._tag_type_value = r1;
            return r1;
        }

        public Builder after_txts(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.after_txts = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagInfo build() {
            return new TagInfo(this.tag_type, this._tag_type_value, Boolean.valueOf(this.is_same), this.txt, Integer.valueOf(this.index), this.after_txts, super.buildUnknownFields());
        }

        public Builder index(Integer r1) {
            this.index = r1.intValue();
            return this;
        }

        public Builder is_same(Boolean r1) {
            this.is_same = r1.booleanValue();
            return this;
        }

        public Builder tag_type(TagType r2) {
            this.tag_type = r2;
            if (r2 == TagType.UNRECOGNIZED) goto L5;
            this._tag_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder txt(String r1) {
            this.txt = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TagInfo> r0 = ProtoAdapter.newMessageAdapter(TagInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAG_TYPE = TagType.TT_IceBreak;
        DEFAULT_IS_SAME = Boolean.FALSE;
        DEFAULT_INDEX = 0;
    }

    public TagInfo(TagType r9, int r10, Boolean r11, String r12, Integer r13, List<String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public TagInfo(TagType r2, int r3, Boolean r4, String r5, Integer r6, List<String> r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TAG_TYPE.getValue();
        this.tag_type = r2;
        this._tag_type_value = r3;
        this.is_same = r4;
        this.txt = r5;
        this.index = r6;
        this.after_txts = Internal.immutableCopyOf("after_txts", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagInfo) == true) goto L8;
        return false;
    L8:
        TagInfo r6 = (TagInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.tag_type, r6.tag_type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._tag_type_value), Integer.valueOf(r6._tag_type_value)) == false) goto L23;
        if (Internal.equals(this.is_same, r6.is_same) == false) goto L23;
        if (Internal.equals(this.txt, r6.txt) == false) goto L23;
        if (Internal.equals(this.index, r6.index) == false) goto L23;
        if (this.after_txts.equals(r6.after_txts) == false) goto L23;
        return true;
    }

    public final int getTag_typeValue() {
        return this._tag_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        TagType r2 = this.tag_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._tag_type_value) * 37;
        Boolean r6 = this.is_same;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.txt;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.index;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.after_txts.hashCode();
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
        r0.tag_type = this.tag_type;
        Builder.access$002(r0, this._tag_type_value);
        r0.is_same = this.is_same.booleanValue();
        r0.txt = this.txt;
        r0.index = this.index.intValue();
        r0.after_txts = Internal.copyOf(this.after_txts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
