package net.ihago.recommend.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TabInfo extends AndroidMessage<TabInfo, Builder> {
    public static final ProtoAdapter<TabInfo> ADAPTER = null;
    public static final Parcelable.Creator<TabInfo> CREATOR = null;
    public static final Boolean DEFAULT_IS_DEFAULT = null;
    public static final String DEFAULT_TAB_NAME = "";
    public static final Integer DEFAULT_TID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.recommend.api.family.Family#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Family> families;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_default;

    @WireField(adapter = "common.Page#ADAPTER", tag = 11)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tab_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tid;

    public static final class Builder extends Message.Builder<TabInfo, Builder> {
        public List<Family> families;
        public boolean is_default;
        public Page page;
        public String tab_name;
        public int tid;

        public Builder() {
            this.families = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabInfo build() {
            return new TabInfo(Integer.valueOf(this.tid), this.tab_name, Boolean.valueOf(this.is_default), this.families, this.page, super.buildUnknownFields());
        }

        public Builder families(List<Family> r1) {
            Internal.checkElementsNotNull(r1);
            this.families = r1;
            return this;
        }

        public Builder is_default(Boolean r1) {
            this.is_default = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder tab_name(String r1) {
            this.tab_name = r1;
            return this;
        }

        public Builder tid(Integer r1) {
            this.tid = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TabInfo> r0 = ProtoAdapter.newMessageAdapter(TabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0;
        DEFAULT_IS_DEFAULT = Boolean.FALSE;
    }

    public TabInfo(Integer r8, String r9, Boolean r10, List<Family> r11, Page r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TabInfo(Integer r2, String r3, Boolean r4, List<Family> r5, Page r6, ByteString r7) {
        super(ADAPTER, r7);
        this.tid = r2;
        this.tab_name = r3;
        this.is_default = r4;
        this.families = Internal.immutableCopyOf("families", r5);
        this.page = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabInfo) == true) goto L8;
        return false;
    L8:
        TabInfo r6 = (TabInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L21;
        if (Internal.equals(this.tab_name, r6.tab_name) == false) goto L21;
        if (Internal.equals(this.is_default, r6.is_default) == false) goto L21;
        if (this.families.equals(r6.families) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tab_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_default;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.families.hashCode()) * 37;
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
        r0.tid = this.tid.intValue();
        r0.tab_name = this.tab_name;
        r0.is_default = this.is_default.booleanValue();
        r0.families = Internal.copyOf(this.families);
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
