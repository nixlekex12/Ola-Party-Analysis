package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GroupTab extends AndroidMessage<GroupTab, Builder> {
    public static final ProtoAdapter<GroupTab> ADAPTER = null;
    public static final Parcelable.Creator<GroupTab> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TAG_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer cat_id;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer tag_id;

    public static final class Builder extends Message.Builder<GroupTab, Builder> {
        public int cat_id;
        public List<RoomTabItem> channels;
        public String name;
        public long tab_id;
        public int tag_id;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GroupTab build() {
            return new GroupTab(Long.valueOf(this.tab_id), this.name, Integer.valueOf(this.cat_id), Integer.valueOf(this.tag_id), this.channels, super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder tag_id(Integer r1) {
            this.tag_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GroupTab> r0 = ProtoAdapter.newMessageAdapter(GroupTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        DEFAULT_CAT_ID = 0;
        DEFAULT_TAG_ID = 0;
    }

    public GroupTab(Long r8, String r9, Integer r10, Integer r11, List<RoomTabItem> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GroupTab(Long r2, String r3, Integer r4, Integer r5, List<RoomTabItem> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.tab_id = r2;
        this.name = r3;
        this.cat_id = r4;
        this.tag_id = r5;
        this.channels = Internal.immutableCopyOf("channels", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupTab) == true) goto L8;
        return false;
    L8:
        GroupTab r6 = (GroupTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L21;
        if (Internal.equals(this.name, r6.name) == false) goto L21;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L21;
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L21;
        if (this.channels.equals(r6.channels) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.cat_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.tag_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.channels.hashCode();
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
        r0.tab_id = this.tab_id.longValue();
        r0.name = this.name;
        r0.cat_id = this.cat_id.intValue();
        r0.tag_id = this.tag_id.intValue();
        r0.channels = Internal.copyOf(this.channels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
