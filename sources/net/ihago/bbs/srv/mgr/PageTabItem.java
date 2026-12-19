package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PageTabItem extends AndroidMessage<PageTabItem, Builder> {
    public static final ProtoAdapter<PageTabItem> ADAPTER = null;
    public static final Parcelable.Creator<PageTabItem> CREATOR = null;
    public static final Integer DEFAULT_PAGE_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer page_tab_type;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.SubTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<SubTabItem> sub_list;

    public static final class Builder extends Message.Builder<PageTabItem, Builder> {
        public int page_tab_type;
        public List<SubTabItem> sub_list;

        public Builder() {
            this.sub_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PageTabItem build() {
            return new PageTabItem(Integer.valueOf(this.page_tab_type), this.sub_list, super.buildUnknownFields());
        }

        public Builder page_tab_type(Integer r1) {
            this.page_tab_type = r1.intValue();
            return this;
        }

        public Builder sub_list(List<SubTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PageTabItem> r0 = ProtoAdapter.newMessageAdapter(PageTabItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PAGE_TAB_TYPE = 0;
    }

    public PageTabItem(Integer r2, List<SubTabItem> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PageTabItem(Integer r2, List<SubTabItem> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.page_tab_type = r2;
        this.sub_list = Internal.immutableCopyOf("sub_list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PageTabItem) == true) goto L8;
        return false;
    L8:
        PageTabItem r6 = (PageTabItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.page_tab_type, r6.page_tab_type) == false) goto L15;
        if (this.sub_list.equals(r6.sub_list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.page_tab_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.sub_list.hashCode();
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
        r0.page_tab_type = this.page_tab_type.intValue();
        r0.sub_list = Internal.copyOf(this.sub_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
