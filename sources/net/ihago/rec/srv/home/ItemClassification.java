package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemClassification extends AndroidMessage<ItemClassification, Builder> {
    public static final ProtoAdapter<ItemClassification> ADAPTER = null;
    public static final Parcelable.Creator<ItemClassification> CREATOR = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.ItemGame#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ItemGame> Games;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String URL;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ItemClassification, Builder> {
        public List<ItemGame> Games;
        public String Name;
        public String URL;

        public Builder() {
            this.Games = Internal.newMutableList();
        }

        public Builder Games(List<ItemGame> r1) {
            Internal.checkElementsNotNull(r1);
            this.Games = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder URL(String r1) {
            this.URL = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemClassification build() {
            return new ItemClassification(this.Name, this.URL, this.Games, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ItemClassification> r0 = ProtoAdapter.newMessageAdapter(ItemClassification.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ItemClassification(String r2, String r3, List<ItemGame> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ItemClassification(String r2, String r3, List<ItemGame> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.Name = r2;
        this.URL = r3;
        this.Games = Internal.immutableCopyOf("Games", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemClassification) == true) goto L8;
        return false;
    L8:
        ItemClassification r6 = (ItemClassification) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.Name, r6.Name) == false) goto L17;
        if (Internal.equals(this.URL, r6.URL) == false) goto L17;
        if (this.Games.equals(r6.Games) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.Name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.URL;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.Games.hashCode();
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
        r0.Name = this.Name;
        r0.URL = this.URL;
        r0.Games = Internal.copyOf(this.Games);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
