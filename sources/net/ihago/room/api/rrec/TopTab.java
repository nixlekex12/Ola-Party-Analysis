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
public final class TopTab extends AndroidMessage<TopTab, Builder> {
    public static final ProtoAdapter<TopTab> ADAPTER = null;
    public static final Parcelable.Creator<TopTab> CREATOR = null;
    public static final Boolean DEFAULT_IS_DEFAULT = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_default;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "net.ihago.room.api.rrec.Tab#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<Tab> tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer top_tab_type;

    public static final class Builder extends Message.Builder<TopTab, Builder> {
        public boolean is_default;
        public String name;
        public List<Tab> tabs;
        public int top_tab_type;

        public Builder() {
            this.tabs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TopTab build() {
            return new TopTab(this.name, Boolean.valueOf(this.is_default), Integer.valueOf(this.top_tab_type), this.tabs, super.buildUnknownFields());
        }

        public Builder is_default(Boolean r1) {
            this.is_default = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder tabs(List<Tab> r1) {
            Internal.checkElementsNotNull(r1);
            this.tabs = r1;
            return this;
        }

        public Builder top_tab_type(Integer r1) {
            this.top_tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TopTab> r0 = ProtoAdapter.newMessageAdapter(TopTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_DEFAULT = Boolean.FALSE;
        DEFAULT_TOP_TAB_TYPE = 0;
    }

    public TopTab(String r7, Boolean r8, Integer r9, List<Tab> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TopTab(String r2, Boolean r3, Integer r4, List<Tab> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.name = r2;
        this.is_default = r3;
        this.top_tab_type = r4;
        this.tabs = Internal.immutableCopyOf("tabs", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TopTab) == true) goto L8;
        return false;
    L8:
        TopTab r6 = (TopTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.is_default, r6.is_default) == false) goto L19;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L19;
        if (this.tabs.equals(r6.tabs) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_default;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.top_tab_type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.tabs.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.name = this.name;
        r0.is_default = this.is_default.booleanValue();
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.tabs = Internal.copyOf(this.tabs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
