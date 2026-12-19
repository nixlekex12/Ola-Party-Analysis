package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WordConfig extends AndroidMessage<WordConfig, Builder> {
    public static final ProtoAdapter<WordConfig> ADAPTER = null;
    public static final Parcelable.Creator<WordConfig> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.hitbymouth.WordItem#ADAPTER", tag = 2)
    public final WordItem def_group;

    @WireField(adapter = "net.ihago.money.api.hitbymouth.WordItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<WordItem> groups;

    public static final class Builder extends Message.Builder<WordConfig, Builder> {
        public WordItem def_group;
        public List<WordItem> groups;

        public Builder() {
            this.groups = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WordConfig build() {
            return new WordConfig(this.groups, this.def_group, super.buildUnknownFields());
        }

        public Builder def_group(WordItem r1) {
            this.def_group = r1;
            return this;
        }

        public Builder groups(List<WordItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.groups = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WordConfig> r0 = ProtoAdapter.newMessageAdapter(WordConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public WordConfig(List<WordItem> r2, WordItem r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public WordConfig(List<WordItem> r2, WordItem r3, ByteString r4) {
        super(ADAPTER, r4);
        this.groups = Internal.immutableCopyOf("groups", r2);
        this.def_group = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WordConfig) == true) goto L8;
        return false;
    L8:
        WordConfig r6 = (WordConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.groups.equals(r6.groups) == false) goto L15;
        if (Internal.equals(this.def_group, r6.def_group) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.groups.hashCode()) * 37;
        WordItem r2 = this.def_group;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.groups = Internal.copyOf(this.groups);
        r0.def_group = this.def_group;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
