package br.com.dio.services;

import java.util.*;

import static br.com.dio.services.EventEnum.CLEAR_SPACE;

public class NotifierService {

    private Map<EventEnum, List<CustomEventListener>> listeners = new HashMap<>() {{
        put(CLEAR_SPACE, new ArrayList<>());
    }};

    public interface CustomEventListener {
        void update(EventEnum event);
    }

    public void subscribe(final EventEnum eventType, CustomEventListener listener){
        List<CustomEventListener> selectedListeners = listeners.get(eventType);
        if(selectedListeners != null){
            selectedListeners.add(listener);
        } else {
            listeners.put(eventType, new ArrayList<>(List.of(listener)));
        }
    }

    public void notify(final EventEnum eventType){
        List<CustomEventListener> selectedListeners = listeners.get(eventType);
        if(selectedListeners != null){
            selectedListeners.forEach(l -> l.update(eventType));
        }
    }

}
