package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;
import pageitem.Tab;

/* JADX INFO: loaded from: classes10.dex */
public final class TagTab extends AndroidMessage<TagTab, Builder> {
    public static final ProtoAdapter<TagTab> ADAPTER = null;
    public static final Parcelable.Creator<TagTab> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagDynamic#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<TagDynamic> dynamic;

    @WireField(adapter = "pageitem.Tab#ADAPTER", tag = 1)
    public final Tab tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> tag_covers;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Tag> tags;

    public static final class Builder extends Message.Builder<TagTab, Builder> {
        public List<TagDynamic> dynamic;
        public Tab tab;
        public List<String> tag_covers;
        public List<Tag> tags;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.dynamic = Internal.newMutableList();
            this.tag_covers = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagTab build() {
            return new TagTab(this.tab, this.tags, this.dynamic, this.tag_covers, super.buildUnknownFields());
        }

        public Builder dynamic(List<TagDynamic> r1) {
            Internal.checkElementsNotNull(r1);
            this.dynamic = r1;
            return this;
        }

        public Builder tab(Tab r1) {
            this.tab = r1;
            return this;
        }

        public Builder tag_covers(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_covers = r1;
            return this;
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TagTab> r0 = ProtoAdapter.newMessageAdapter(TagTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TagTab(Tab r7, List<Tag> r8, List<TagDynamic> r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TagTab(Tab r2, List<Tag> r3, List<TagDynamic> r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.tab = r2;
        this.tags = Internal.immutableCopyOf("tags", r3);
        this.dynamic = Internal.immutableCopyOf("dynamic", r4);
        this.tag_covers = Internal.immutableCopyOf("tag_covers", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagTab) == true) goto L8;
        return false;
    L8:
        TagTab r6 = (TagTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.tab, r6.tab) == false) goto L19;
        if (this.tags.equals(r6.tags) == false) goto L19;
        if (this.dynamic.equals(r6.dynamic) == false) goto L19;
        if (this.tag_covers.equals(r6.tag_covers) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Tab r2 = this.tab;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.tags.hashCode()) * 37) + this.dynamic.hashCode()) * 37) + this.tag_covers.hashCode();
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
        r0.tab = this.tab;
        r0.tags = Internal.copyOf(this.tags);
        r0.dynamic = Internal.copyOf(this.dynamic);
        r0.tag_covers = Internal.copyOf(this.tag_covers);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
