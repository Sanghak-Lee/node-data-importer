코드컨벤션

1. 안쪽은 바깥쪽을 몰라야 한다.

- 받는쪽에서 DTO 정의
- 변환도 밖에서 안쪽으로
  - DTO -> Domain 변환은 DTO
  - Entity -> Domain 변환은 Entity

Presentation <-> Controller([DTO](request, response)
    
Controller <-> Service([DTO](?, ?))

Service <-> Service([DOMAIN](model)))

Service([DTO](Query,Entity)) <-> Infra(DB)

Service([DTO](Param,Result)) <-> Infra(API)

