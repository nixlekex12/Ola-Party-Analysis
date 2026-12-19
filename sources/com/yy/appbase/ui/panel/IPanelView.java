package com.yy.appbase.ui.panel;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface IPanelView {

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type FAMILY = null;
        public static final Type IM = null;
        public static final Type SESSION = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{SESSION, IM, FAMILY};
        }

        static {
            SESSION = new Type("SESSION", 0);
            IM = new Type("IM", 1);
            FAMILY = new Type("FAMILY", 2);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public static final class a {
        public static boolean a(@NotNull IPanelView r0) {
            return false;
        }
    }

    boolean Y6();

    @NotNull
    Type getType();

    @NotNull
    View getView();

    void onDetach();

    void onHide();

    void onShow();
}
