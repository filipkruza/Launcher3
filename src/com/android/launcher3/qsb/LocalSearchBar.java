package com.android.launcher3.qsb;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

import com.android.launcher3.AbstractFloatingView;
import com.android.launcher3.ExtendedEditText;
import com.android.launcher3.Launcher;
import com.android.launcher3.LauncherState;
import com.android.launcher3.anim.AnimationSuccessListener;
import com.android.launcher3.views.ActivityContext;

/** Local hotseat search entry point for the standalone launcher. */
public class LocalSearchBar extends TextView {

    public LocalSearchBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        setOnClickListener(view -> openSearch());
    }

    private void openSearch() {
        Context activity = ActivityContext.lookupContextNoThrow(getContext());
        if (!(activity instanceof Launcher launcher)) {
            return;
        }

        AbstractFloatingView.closeAllOpenViews(launcher);
        launcher.getStateManager().goToState(LauncherState.ALL_APPS, true,
                new AnimationSuccessListener() {
                    @Override
                    public void onAnimationSuccess(Animator animator) {
                        ExtendedEditText search =
                                launcher.getAppsView().getSearchUiManager().getEditText();
                        if (search != null) {
                            search.post(() -> {
                                if (launcher.isInState(LauncherState.ALL_APPS)) {
                                    search.showKeyboard();
                                }
                            });
                        }
                    }
                });
    }
}
