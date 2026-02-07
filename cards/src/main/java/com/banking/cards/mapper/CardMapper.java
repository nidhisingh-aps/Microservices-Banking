package com.banking.cards.mapper;

import com.banking.cards.dto.CardsDto;
import com.banking.cards.entity.Cards;


public class CardMapper {

    public static CardsDto mapToCardsDto(Cards card, CardsDto cardsDto) {
        cardsDto.setCardNumber(card.getCardNumber());
        cardsDto.setCardType(card.getCardType());
        cardsDto.setAmountUsed(card.getAmountUsed());
        cardsDto.setTotalLimit(card.getTotalLimit());
        cardsDto.setMobileNumber(card.getMobileNumber());
        cardsDto.setAvailableAmount(card.getAvailableAmount());
        return cardsDto;
    }

    public static Cards mapToCards(CardsDto cardsDto, Cards cards) {
        cards.setCardNumber(cardsDto.getCardNumber());
        cards.setCardType(cardsDto.getCardType());
        cards.setAmountUsed(cardsDto.getAmountUsed());
        cards.setTotalLimit(cardsDto.getTotalLimit());
        cards.setMobileNumber(cardsDto.getMobileNumber());
        cards.setAvailableAmount(cardsDto.getAvailableAmount());
        return cards;
    }
}
