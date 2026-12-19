package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameConfig extends AndroidMessage<GameConfig, Builder> {
    public static final ProtoAdapter<GameConfig> ADAPTER = null;
    public static final Parcelable.Creator<GameConfig> CREATOR = null;
    public static final String DEFAULT_BACKGROUND = "";
    public static final Boolean DEFAULT_ENABLE_MILITARY_IMG = null;
    public static final String DEFAULT_GAME_NAME = "";
    public static final String DEFAULT_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean enable_military_img;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameConfig$FieldConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FieldConfig> fields;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    public static final class Builder extends Message.Builder<GameConfig, Builder> {
        public String background;
        public boolean enable_military_img;
        public List<FieldConfig> fields;
        public String game_name;
        public String icon;

        public Builder() {
            this.fields = Internal.newMutableList();
        }

        public Builder background(String r1) {
            this.background = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameConfig build() {
            return new GameConfig(this.fields, this.background, this.icon, this.game_name, Boolean.valueOf(this.enable_military_img), super.buildUnknownFields());
        }

        public Builder enable_military_img(Boolean r1) {
            this.enable_military_img = r1.booleanValue();
            return this;
        }

        public Builder fields(List<FieldConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.fields = r1;
            return this;
        }

        public Builder game_name(String r1) {
            this.game_name = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }
    }

    public static final class FieldConfig extends AndroidMessage<FieldConfig, Builder> {
        public static final ProtoAdapter<FieldConfig> ADAPTER = null;
        public static final Parcelable.Creator<FieldConfig> CREATOR = null;
        public static final String DEFAULT_FIELD = "";
        public static final String DEFAULT_FIELD_DESC = "";
        public static final String DEFAULT_FIELD_TYPE = "";
        public static final Boolean DEFAULT_REQUIRED = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String field;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String field_desc;

        @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameConfig$FieldConfig$FieldSelectorConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
        public final List<FieldSelectorConfig> field_options;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String field_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
        public final Boolean required;

        public static final class Builder extends Message.Builder<FieldConfig, Builder> {
            public String field;
            public String field_desc;
            public List<FieldSelectorConfig> field_options;
            public String field_type;
            public boolean required;

            public Builder() {
                this.field_options = Internal.newMutableList();
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public FieldConfig build() {
                return new FieldConfig(this.field, this.field_type, this.field_desc, this.field_options, Boolean.valueOf(this.required), super.buildUnknownFields());
            }

            public Builder field(String r1) {
                this.field = r1;
                return this;
            }

            public Builder field_desc(String r1) {
                this.field_desc = r1;
                return this;
            }

            public Builder field_options(List<FieldSelectorConfig> r1) {
                Internal.checkElementsNotNull(r1);
                this.field_options = r1;
                return this;
            }

            public Builder field_type(String r1) {
                this.field_type = r1;
                return this;
            }

            public Builder required(Boolean r1) {
                this.required = r1.booleanValue();
                return this;
            }
        }

        public static final class FieldSelectorConfig extends AndroidMessage<FieldSelectorConfig, Builder> {
            public static final ProtoAdapter<FieldSelectorConfig> ADAPTER = null;
            public static final Parcelable.Creator<FieldSelectorConfig> CREATOR = null;
            public static final String DEFAULT_DESC = "";
            public static final Boolean DEFAULT_IS_UNSET_VALUE = null;
            public static final String DEFAULT_VALUE = "";
            private static final long serialVersionUID = 0;
            private boolean __isDefaultInstance;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
            public final String desc;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
            public final Boolean is_unset_value;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
            public final String value;

            public static final class Builder extends Message.Builder<FieldSelectorConfig, Builder> {
                public String desc;
                public boolean is_unset_value;
                public String value;

                public Builder() {
                }

                @Override // com.squareup.wire.Message.Builder
                public /* bridge */ /* synthetic */ Message build() {
                    return build();
                }

                @Override // com.squareup.wire.Message.Builder
                public FieldSelectorConfig build() {
                    return new FieldSelectorConfig(this.value, this.desc, Boolean.valueOf(this.is_unset_value), super.buildUnknownFields());
                }

                public Builder desc(String r1) {
                    this.desc = r1;
                    return this;
                }

                public Builder is_unset_value(Boolean r1) {
                    this.is_unset_value = r1.booleanValue();
                    return this;
                }

                public Builder value(String r1) {
                    this.value = r1;
                    return this;
                }
            }

            static {
                ProtoAdapter<FieldSelectorConfig> r0 = ProtoAdapter.newMessageAdapter(FieldSelectorConfig.class);
                ADAPTER = r0;
                CREATOR = AndroidMessage.newCreator(r0);
                DEFAULT_IS_UNSET_VALUE = Boolean.FALSE;
            }

            public FieldSelectorConfig(String r2, String r3, Boolean r4) {
                this(r2, r3, r4, ByteString.EMPTY);
            }

            public FieldSelectorConfig(String r2, String r3, Boolean r4, ByteString r5) {
                super(ADAPTER, r5);
                this.value = r2;
                this.desc = r3;
                this.is_unset_value = r4;
            }

            public final boolean __isDefaultInstance() {
                return this.__isDefaultInstance;
            }

            public boolean equals(Object r5) {
                if (r5 != this) goto L6;
                return true;
            L6:
                if ((r5 instanceof FieldSelectorConfig) == true) goto L8;
                return false;
            L8:
                FieldSelectorConfig r6 = (FieldSelectorConfig) r5;
                if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
            L17:
                return false;
            L11:
                if (Internal.equals(this.value, r6.value) == false) goto L17;
                if (Internal.equals(this.desc, r6.desc) == false) goto L17;
                if (Internal.equals(this.is_unset_value, r6.is_unset_value) == false) goto L17;
                return true;
            }

            public int hashCode() {
                int r0 = this.hashCode;
                if (r0 != 0) goto L17;
                int r1 = unknownFields().hashCode() * 37;
                String r2 = this.value;
                int r3 = 0;
                if (r2 == null) goto L7;
                int r4 = r2.hashCode();
            L8:
                int r5 = (r1 + r4) * 37;
                String r6 = this.desc;
                if (r6 == null) goto L11;
                int r7 = r6.hashCode();
            L12:
                int r8 = (r5 + r7) * 37;
                Boolean r9 = this.is_unset_value;
                if (r9 == null) goto L15;
                r3 = r9.hashCode();
            L15:
                int r10 = r8 + r3;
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
                r0.value = this.value;
                r0.desc = this.desc;
                r0.is_unset_value = this.is_unset_value.booleanValue();
                r0.addUnknownFields(unknownFields());
                return r0;
            }
        }

        static {
            ProtoAdapter<FieldConfig> r0 = ProtoAdapter.newMessageAdapter(FieldConfig.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_REQUIRED = Boolean.FALSE;
        }

        public FieldConfig(String r8, String r9, String r10, List<FieldSelectorConfig> r11, Boolean r12) {
            this(r8, r9, r10, r11, r12, ByteString.EMPTY);
        }

        public FieldConfig(String r2, String r3, String r4, List<FieldSelectorConfig> r5, Boolean r6, ByteString r7) {
            super(ADAPTER, r7);
            this.field = r2;
            this.field_type = r3;
            this.field_desc = r4;
            this.field_options = Internal.immutableCopyOf("field_options", r5);
            this.required = r6;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof FieldConfig) == true) goto L8;
            return false;
        L8:
            FieldConfig r6 = (FieldConfig) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L21:
            return false;
        L11:
            if (Internal.equals(this.field, r6.field) == false) goto L21;
            if (Internal.equals(this.field_type, r6.field_type) == false) goto L21;
            if (Internal.equals(this.field_desc, r6.field_desc) == false) goto L21;
            if (this.field_options.equals(r6.field_options) == false) goto L21;
            if (Internal.equals(this.required, r6.required) == false) goto L21;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.field;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            String r6 = this.field_type;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.field_desc;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (((r8 + r10) * 37) + this.field_options.hashCode()) * 37;
            Boolean r12 = this.required;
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
            r0.field = this.field;
            r0.field_type = this.field_type;
            r0.field_desc = this.field_desc;
            r0.field_options = Internal.copyOf(this.field_options);
            r0.required = this.required.booleanValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GameConfig> r0 = ProtoAdapter.newMessageAdapter(GameConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENABLE_MILITARY_IMG = Boolean.FALSE;
    }

    public GameConfig(List<FieldConfig> r8, String r9, String r10, String r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GameConfig(List<FieldConfig> r2, String r3, String r4, String r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.fields = Internal.immutableCopyOf("fields", r2);
        this.background = r3;
        this.icon = r4;
        this.game_name = r5;
        this.enable_military_img = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameConfig) == true) goto L8;
        return false;
    L8:
        GameConfig r6 = (GameConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.fields.equals(r6.fields) == false) goto L21;
        if (Internal.equals(this.background, r6.background) == false) goto L21;
        if (Internal.equals(this.icon, r6.icon) == false) goto L21;
        if (Internal.equals(this.game_name, r6.game_name) == false) goto L21;
        if (Internal.equals(this.enable_military_img, r6.enable_military_img) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.fields.hashCode()) * 37;
        String r2 = this.background;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.game_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.enable_military_img;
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
        r0.fields = Internal.copyOf(this.fields);
        r0.background = this.background;
        r0.icon = this.icon;
        r0.game_name = this.game_name;
        r0.enable_military_img = this.enable_military_img.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
